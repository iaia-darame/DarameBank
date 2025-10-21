package com.blog.dtos;

import com.blog.entities.Account;
import com.blog.entities.TransactionType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDateTime;

public class TransactionDTO {
    private Long id;

    @NotNull
    private Long senderAccountId;

    @NotNull
    private Long receiverAccountId;

    @NotNull
    private TransactionType transactionType;

    @NotNull
    @Min(value = 0)
    private double ammount;

    @NotNull
    private boolean status;

    @NotNull
    private LocalDateTime created_at;
}
