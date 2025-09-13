package com.spworkflow.org.config;

import com.spworkflow.org.entities.Role;
import com.spworkflow.org.entities.User;
import com.spworkflow.org.entities.UserRole;
import com.spworkflow.org.repositories.BlacklistedTokenRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JwtServiceImpl implements JwtService {

    private final RedisTemplate<String, String> redisTemplate;
    @Value("${security.jwt.secret}")
    private String secret;
    @Value("${security.jwt.expiration}")
    private long jwtExpirationMs;
    @Value("${security.jwt.refresh-token-expiration}")
    private long refreshExpirationMs;
    private UserDetailsService userDetailsService;
    private BlacklistedTokenRepository blacklistRepository;

    @Autowired
    public JwtServiceImpl(
            @Qualifier("redisTemplate") RedisTemplate<String, String> redisTemplate,
            UserDetailsService userDetailsService,
            BlacklistedTokenRepository blacklistRepository
    ) {
        this.redisTemplate = redisTemplate;
        this.userDetailsService = userDetailsService;
        this.blacklistRepository = blacklistRepository;
    }

    private Key getSigningKey() {
        byte[] keyBytes = Base64.getDecoder().decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    @Override
    public String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("role", getCommaSeparatedCodes(getUserRole(user)))
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public String generateRefreshToken(User user) {
        return Jwts.builder()
                .setSubject(user.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + refreshExpirationMs))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public boolean isTokenValid(String token, User user) {
        final String username = extractUsername(token);
        return (username.equals(user.getEmail()) && !isTokenExpired(token) && !blacklistRepository.existsByToken(token));
    }

    @Override
    public boolean isValidRefreshToken(String token) {
        try {
            final String username = extractUsername(token);
            userDetailsService.loadUserByUsername(username); // will throw if invalid
            return !isTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    @Override
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Set<Role> getUserRole(User user) {
        return user.getUserRoles().stream()
                .filter(ur -> ur.getRole() != null && "ACTIVE".equalsIgnoreCase(ur.getStatus())) // optional filter
                .map(UserRole::getRole)
                .collect(Collectors.toSet());
    }

    private String getCommaSeparatedCodes(Set<Role> roles) {
        return roles.stream()
                .map(Role::getCode)
                .collect(Collectors.joining(","));
    }
}

