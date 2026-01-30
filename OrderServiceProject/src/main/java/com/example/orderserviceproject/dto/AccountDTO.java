package com.example.orderserviceproject.dto;

public class AccountDTO {
    private Long accountId;
    private String accountName;
    private String email;

    public AccountDTO() {
    }

    public AccountDTO(Long accountId, String accountName, String email) {
        this.accountId = accountId;
        this.accountName = accountName;
        this.email = email;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
