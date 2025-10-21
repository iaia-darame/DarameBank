package com.blog.services;

import com.blog.entities.TransactionType;
import com.blog.repositories.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Service
public class TransactionService {

    private TransactionRepository transactionRepository;

    public TransactionService(){
        this.transactionRepository = transactionRepository;
    }

    public String generatorId(TransactionType transactionType){
        Random random = new Random();
        LocalDateTime now = LocalDateTime.now();
        String dataFormat = now.format(DateTimeFormatter.ofPattern("yyMMdd"));

        String time = now.format(DateTimeFormatter.ofPattern("HHmm"));

        // Para os ultimos digitos
        char letter = (char) ('A' + random.nextInt(26));
        int number = random.nextInt(900000) + 100000;

        return String.format("%s%s.%s.%c%d", transactionType, dataFormat, time, letter, number);
    }


}
