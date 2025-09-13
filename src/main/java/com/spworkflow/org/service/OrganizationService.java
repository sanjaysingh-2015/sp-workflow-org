package com.spworkflow.org.service;

import com.spworkflow.org.dto.request.OrganizationRequest;
import com.spworkflow.org.dto.response.OrganizationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface OrganizationService {
    OrganizationResponse addOrganization(OrganizationRequest request);

    OrganizationResponse updateOrganization(String code, OrganizationRequest request);

    OrganizationResponse deleteOrganization(String code);

    OrganizationResponse getOrganizationByCode(String code);

    List<OrganizationResponse> getOrganizationList();

    Page<OrganizationResponse> searchOrganizations(Map<String, String> filters, Pageable pageable);
}
