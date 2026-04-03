package com.insurance.customerservice.controller;


import com.insurance.customerservice.dto.CustomerWithPoliciesResponseDTO;
import com.insurance.customerservice.model.Customer;
import com.insurance.customerservice.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @GetMapping("/{id}/with-policies")
    public ResponseEntity<CustomerWithPoliciesResponseDTO> getCustomerWithPolicies(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomerWithPolicies(id));
    }
}
