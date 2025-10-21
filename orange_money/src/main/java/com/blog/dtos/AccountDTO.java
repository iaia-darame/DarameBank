package com.blog.dtos;

import com.blog.entities.AccountType;
import com.blog.entities.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.io.Serial;
import java.time.LocalDateTime;

public class AccountDTO {

    private Long accountNumber;

    @NotNull
    private Long user;

    @NotNull
    private Long accountTypeId;

    @NotNull
    @Min(value = 0)
    private double balance;

    @NotNull
    private Integer pin;

    @NotNull
    private boolean status;

    private LocalDateTime created_at;

    private LocalDateTime updated_at;

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getAccountType() {
        return accountTypeId;
    }

    public void setAccountType(Long accountTypeId) {
        this.accountTypeId = accountTypeId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Integer getPin() {
        return pin;
    }

    public void setPin(Integer pin) {
        this.pin = pin;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public LocalDateTime getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }
}
