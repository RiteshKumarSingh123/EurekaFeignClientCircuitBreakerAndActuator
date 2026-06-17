package com.example.ProjectFeignClinet.model;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Bank {
    private int id;
    private String name;
    private String employees;
    private String address;
    private String bankId;
    private LocalDateTime insertedAt;
    private LocalDateTime updatedAt;
}
