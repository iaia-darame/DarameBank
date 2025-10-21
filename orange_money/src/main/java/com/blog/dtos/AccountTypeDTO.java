package com.blog.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AccountTypeDTO {

    private Long id;

    @NotNull
    private String accountType;

    @Min(value = 0)
    private double ammountLimit;

    @NotNull
    private boolean status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getAmmountLimit() {
        return ammountLimit;
    }

    public void setAmmountLimit(double ammountLimit) {
        this.ammountLimit = ammountLimit;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
