package com.example.ProjectFeignClinet.consumer;

import com.example.ProjectFeignClinet.model.Bank;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@FeignClient(name="demo",url="http://192.168.10.186:8081")
public interface BankConsumer {

    @GetMapping("/demo/bankList")
    public ResponseEntity<List<Bank>> getBankList();

    @GetMapping("/demo/getBankById")
    public ResponseEntity<Optional<Bank>> getBankById(@RequestParam int id);

    @PostMapping("/demo/saveBank")
    public ResponseEntity<Bank> saveBank(@RequestBody Bank bank);

    @PutMapping("/demo/updateBank")
    public ResponseEntity<Bank> updateBank(@RequestBody Bank bank);

    @DeleteMapping("/demo/deleteById")
    public ResponseEntity<Void>  deleteById(@RequestParam int id);
}
