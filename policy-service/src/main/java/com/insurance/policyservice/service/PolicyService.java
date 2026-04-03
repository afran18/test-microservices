package com.insurance.policyservice.service;

import com.insurance.policyservice.dto.CustomerResponse;
import com.insurance.policyservice.model.Policy;
import com.insurance.policyservice.repository.PolicyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class PolicyService {

    private static final Logger log = LoggerFactory.getLogger(PolicyService.class);

    private final PolicyRepository policyRepository;
    private final RestTemplate restTemplate;

    @Value("${customer.service.url}")
    private String customerServiceUrl;

    public PolicyService(PolicyRepository policyRepository, RestTemplate restTemplate) {
        this.policyRepository = policyRepository;
        this.restTemplate = restTemplate;
    }

    public Policy createPolicy(Policy policy) {

        // --- INTER-SERVICE CALL STARTS HERE ---
        String url = customerServiceUrl + "/customers/" + policy.getCustomerId();
        log.info("Calling Customer Service at: {}", url);

        try {
            CustomerResponse customer = restTemplate.getForObject(url, CustomerResponse.class);
            log.info("Customer verified: {}", customer.getName());

        } catch (HttpClientErrorException.NotFound e) {
            throw new RuntimeException("Customer with ID " + policy.getCustomerId() + " does not exist!");
        }
        // --- INTER-SERVICE CALL ENDS HERE ---

        return policyRepository.save(policy);
    }

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }

    public List<Policy> getPoliciesByCustomer(Long customerId) {
        return policyRepository.findByCustomerId(customerId);
    }
}