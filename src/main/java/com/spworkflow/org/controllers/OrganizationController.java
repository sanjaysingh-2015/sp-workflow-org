package com.spworkflow.org.controllers;

import com.spworkflow.org.dto.request.OrganizationRequest;
import com.spworkflow.org.dto.response.ApiSuccess;
import com.spworkflow.org.service.OrganizationService;
import com.spworkflow.org.utils.ResponseUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/organization")
@RequiredArgsConstructor
public class OrganizationController {
    private final OrganizationService organizationService;

    @PostMapping
    public ResponseEntity<ApiSuccess> addOrganization(@Valid @RequestBody OrganizationRequest request) {
        return ResponseUtils.buildResponse(HttpStatus.OK, organizationService.addOrganization(request), "Organization Created Successfully", "/org-service/api/organization");
    }

    @PutMapping("/{code}")
    public ResponseEntity<ApiSuccess> updateOrganization(@PathVariable String code, @Valid @RequestBody OrganizationRequest request) {
        return ResponseUtils.buildResponse(HttpStatus.OK, organizationService.updateOrganization(code, request), "Organization Updated Successfully", "/org-service/api/organization/" + code);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<ApiSuccess> deleteOrganization(@PathVariable String code) {
        return ResponseUtils.buildResponse(HttpStatus.OK, organizationService.deleteOrganization(code), "Organization Marked as deleted", "/org-service/api/organization/" + code);
    }

    @GetMapping("/{code}")
    public ResponseEntity<ApiSuccess> getOrganizationByCode(@PathVariable String code) {
        return ResponseUtils.buildResponse(HttpStatus.OK, organizationService.getOrganizationByCode(code), "Organization Details fetched successfully", "/org-service/api/organization/" + code);
    }

    @GetMapping("/all")
    public ResponseEntity<ApiSuccess> getOrganizationList() {
        return ResponseUtils.buildResponse(HttpStatus.OK, organizationService.getOrganizationList(), "Organization List fetched successfully", "/org-service/api/organization/all");
    }

    @GetMapping("/search")
    public ResponseEntity<ApiSuccess> searchOrganizations(
            @RequestParam Map<String, String> filters,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        return ResponseUtils.buildResponse(HttpStatus.OK, organizationService.searchOrganizations(filters, pageable), "Organization List fetched successfully", "/org-service/api/organization/all");
    }
}
