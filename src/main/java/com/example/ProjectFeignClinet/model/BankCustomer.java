package com.example.ProjectFeignClinet.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BankCustomer {

    private int id;
    private String name;
    private String address;
    private String bankName;
    private LocalDateTime visistedAt;
    private LocalDateTime updatedAt;

}
