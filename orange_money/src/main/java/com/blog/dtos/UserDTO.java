package com.blog.dtos;

import com.blog.entities.Account;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import org.hibernate.validator.constraints.UniqueElements;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class UserDTO {

    private Long id;

    @NotBlank(message = "Preencha o campo primeiro nome")
    private String firstname;

    @NotBlank(message = "Preencha o campo segundo nome")
    private String lastname;

    @Past
    @NotNull(message = "Preencha o campo data de nascimento")
    private LocalDate birth;

    @NotBlank(message = "Preencha o campo numero de documento")
    //@Column(unique = true)
    private String number_piece;

    private boolean status;

    //private Set<Long> accountsId;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public LocalDate getBirth() {
        return birth;
    }

    public void setBirth(LocalDate birth) {
        this.birth = birth;
    }

    public String getNumber_piece() {
        return number_piece;
    }

    public void setNumber_piece(String number_piece) {
        this.number_piece = number_piece;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
