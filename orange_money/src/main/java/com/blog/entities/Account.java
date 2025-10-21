package com.blog.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "accounts")
public class Account implements Serializable {

    @Serial
    private final static long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountNumber;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "account_type_id")
    private AccountType accountType;

    private double balance;

    private Integer pin;

    private boolean status;

    private LocalDateTime created_at;

    private LocalDateTime updated_at;

    @OneToMany(mappedBy = "senderAccount", cascade = CascadeType.ALL)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Set<Transaction> senderAccountTransactions = new HashSet<>();

    @OneToMany(mappedBy = "receiverAccount", cascade = CascadeType.ALL)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Set<Transaction> receiverAccountTransactions = new HashSet<>();

    public Account() {
    }

    public Account(Long accountNumber, User user, AccountType accountType, double balance, Integer pin, boolean status, LocalDateTime created_at, LocalDateTime updated_at, Set<Transaction> senderAccountTransactions, Set<Transaction> receiverAccountTransactions) {
        this.accountNumber = accountNumber;
        this.user = user;
        this.accountType = accountType;
        this.balance = balance;
        this.pin = pin;
        this.status = status;
        this.created_at = created_at;
        this.updated_at = updated_at;
        this.senderAccountTransactions = senderAccountTransactions;
        this.receiverAccountTransactions = receiverAccountTransactions;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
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

    public Set<Transaction> getSenderAccountTransactions() {
        return senderAccountTransactions;
    }

    public void setSenderAccountTransactions(Set<Transaction> senderAccountTransactions) {
        this.senderAccountTransactions = senderAccountTransactions;
    }

    public Set<Transaction> getReceiverAccountTransactions() {
        return receiverAccountTransactions;
    }

    public void setReceiverAccountTransactions(Set<Transaction> receiverAccountTransactions) {
        this.receiverAccountTransactions = receiverAccountTransactions;
    }
}
