package com.insurance.customerservice.dto;

import java.util.List;

public class CustomerWithPoliciesResponseDTO {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<PolicyResponseDTO> getPolicies() {
        return policies;
    }

    public void setPolicies(List<PolicyResponseDTO> policies) {
        this.policies = policies;
    }

    private Long id;
    private String name;
    private String email;
    private String phone;
    private List<PolicyResponseDTO> policies;
}
