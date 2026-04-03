package com.insurance.customerservice.service;
import com.insurance.customerservice.dto.CustomerWithPoliciesResponseDTO;
import com.insurance.customerservice.dto.PolicyResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;
import java.util.Arrays;


import com.insurance.customerservice.model.Customer;
import com.insurance.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    private final RestTemplate restTemplate;

    @Value("${policy.service.url}")
    private String policyServiceUrl;

    public CustomerService(CustomerRepository customerRepository,
                           RestTemplate restTemplate) {
        this.customerRepository = customerRepository;
        this.restTemplate = restTemplate;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public CustomerWithPoliciesResponseDTO getCustomerWithPolicies(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        String url = policyServiceUrl + "/policies/customer/" + id;

        PolicyResponseDTO[] policies =
                restTemplate.getForObject(url, PolicyResponseDTO[].class);

        CustomerWithPoliciesResponseDTO response = new CustomerWithPoliciesResponseDTO();
        response.setId(customer.getId());
        response.setName(customer.getName());
        response.setEmail(customer.getEmail());
        response.setPhone(customer.getPhone());
        response.setPolicies(Arrays.asList(policies));

        return response;
    }
}
