package com.insurance.customerservice.dto;

public class PolicyResponseDTO {
        private Long id;
        private String policyNumber;
        private String Type;
        private Long customerId;

        public String getPolicyNumber() {
                return policyNumber;
        }

        public void setPolicyNumber(String policyNumber) {
                this.policyNumber = policyNumber;
        }

        public String getType() {
                return Type;
        }

        public void setType(String policyType) {
                this.Type = policyType;
        }

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public Long getCustomerId() {
                return customerId;
        }

        public void setCustomerId(Long customerId) {
                this.customerId = customerId;
        }
}
