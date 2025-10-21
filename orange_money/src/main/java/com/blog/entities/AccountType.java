package com.blog.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "account_types")
public class AccountType implements Serializable {

    @Serial
    private final static long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_type_name")
    private String accountType;

    @Column(name = "ammount_limit")
    private double ammountLimit;

    private boolean status;

    @OneToMany(mappedBy = "accountType", cascade = CascadeType.ALL)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Set<Account> accounts = new HashSet<>();

    public AccountType() {
    }

    public AccountType(Long id, String accountType, double ammountLimit, boolean status, Set<Account> accounts) {
        this.id = id;
        this.accountType = accountType;
        this.ammountLimit = ammountLimit;
        this.status = status;
        this.accounts = accounts;
    }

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

    public Set<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(Set<Account> accounts) {
        this.accounts = accounts;
    }

}
