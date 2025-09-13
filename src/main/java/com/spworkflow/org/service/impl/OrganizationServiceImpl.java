package com.spworkflow.org.service.impl;

import com.spworkflow.org.dto.request.OrganizationRequest;
import com.spworkflow.org.dto.response.LoggedInUserResponse;
import com.spworkflow.org.dto.response.OrganizationResponse;
import com.spworkflow.org.entities.Organization;
import com.spworkflow.org.enums.EnumStatus;
import com.spworkflow.org.exceptions.DuplicateObjectException;
import com.spworkflow.org.exceptions.InvalidRequestException;
import com.spworkflow.org.exceptions.ResourceNotFoundException;
import com.spworkflow.org.repositories.OrganizationRepository;
import com.spworkflow.org.service.OrganizationService;
import com.spworkflow.org.specification.MembershipPlanSpecification;
import com.spworkflow.org.specification.OrganizationSpecification;
import com.spworkflow.org.utils.ApplicationMapping;
import com.spworkflow.org.utils.CodeGenerationUtils;
import com.spworkflow.org.utils.SecurityContextUtil;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final CodeGenerationUtils codeGenerationUtils;
    private final SecurityContextUtil securityContextUtil;

    @Override
    public OrganizationResponse addOrganization(OrganizationRequest request) {
        LoggedInUserResponse loggedInUser = securityContextUtil.getLoggedInUser();
        if (!organizationRepository.existsByName(request.getName())) {
            ApplicationMapping<Organization, OrganizationRequest> entityMapping = new ApplicationMapping<>();
            Organization organization = entityMapping.convert(request, Organization.class);
            organization.setCreatedBy(loggedInUser.getEmail());
            organization.setCreatedDt(LocalDateTime.now());
            if (StringUtils.isEmpty(organization.getStatus())) {
                organization.setStatus(com.spworkflow.org.enums.EnumStatus.ACTIVE.name());
            }
            organization = organizationRepository.save(organization);
            return convertToResponse(organization);
        } else {
            throw new DuplicateObjectException("addOrganization", "Name", request.getName());
        }
    }

    @Override
    public OrganizationResponse updateOrganization(String code, OrganizationRequest request) {
        if (!StringUtils.isEmpty(request.getCode()) && code.equals(request.getCode())) {
            LoggedInUserResponse loggedInUser = securityContextUtil.getLoggedInUser();
            Organization organization = organizationRepository.findByCode(request.getCode())
                    .orElseThrow(() -> new ResourceNotFoundException("updateOrganization", "Category", request.getCode()));

            organization.setName(request.getName());
            organization.setStatus(EnumStatus.valueOf(request.getStatus()).name());
            organization.setModifiedBy(loggedInUser.getEmail());
            organization.setModifiedDt(LocalDateTime.now());
            organization = organizationRepository.save(organization);
            return convertToResponse(organization);
        } else {
            throw new InvalidRequestException("updateOrganization", "Code", request.getCode());
        }
    }

    @Override
    public OrganizationResponse deleteOrganization(String code) {
        if (!StringUtils.isEmpty(code)) {
            Organization organization = organizationRepository.findByCode(code)
                    .orElseThrow(() -> new ResourceNotFoundException("deleteOrganization", "Code", code));
            LoggedInUserResponse loggedInUser = securityContextUtil.getLoggedInUser();
            organization.setStatus(EnumStatus.DELETED.name());
            organization.setModifiedBy(loggedInUser.getEmail());
            organization.setModifiedDt(LocalDateTime.now());
            organization = organizationRepository.save(organization);
            return convertToResponse(organization);
        } else {
            throw new InvalidRequestException("deleteOrganization", "Code", code);
        }
    }

    @Override
    public OrganizationResponse getOrganizationByCode(String code) {
        if (!StringUtils.isEmpty(code)) {
            Organization organization = organizationRepository.findByCode(code)
                    .orElseThrow(() -> new ResourceNotFoundException("getOrganizationByCode", "Code", code));

            return convertToResponse(organization);
        } else {
            throw new InvalidRequestException("getOrganizationByCode", "Code", code);
        }
    }

    @Override
    public List<OrganizationResponse> getOrganizationList() {
        List<Organization> organizations = organizationRepository.findAll();
        return organizations.stream().map(this::convertToResponse).toList();
    }

    @Override
    public Page<OrganizationResponse> searchOrganizations(Map<String, String> filters, Pageable pageable) {
        Page<Organization> organizations = organizationRepository.findAll(OrganizationSpecification.withFilters(filters), pageable);
        return organizations.map(this::convertToResponse);
    }

    private OrganizationResponse convertToResponse(Organization organization) {
        ApplicationMapping<OrganizationResponse, Organization> responseMapping = new ApplicationMapping<>();
        return responseMapping.convert(organization, OrganizationResponse.class);
    }
}
