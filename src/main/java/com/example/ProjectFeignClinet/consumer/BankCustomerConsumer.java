package com.example.ProjectFeignClinet.consumer;

import com.example.ProjectFeignClinet.model.BankCustomer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@FeignClient(name="demo1",url="http://192.168.10.186:8989")
public interface BankCustomerConsumer {

    @GetMapping("/bankCustomer/getListOfBankCustomer")
    public ResponseEntity<List<BankCustomer>> getListOfBankCustomer();

    @GetMapping("/bankCustomer/getBankCustomerById")
    public ResponseEntity<Optional<BankCustomer>> getBankCustomerById(@RequestParam int id);

    @PostMapping("/bankCustomer/saveBankCustomer")
    public ResponseEntity<BankCustomer> saveBankCustomer(@RequestBody BankCustomer bankCustomer);

    @PutMapping("/bankCustomer/updateBankCustomer")
    public ResponseEntity<BankCustomer> updateBankCustomer(@RequestBody BankCustomer bankCustomer);

    @DeleteMapping("/bankCustomer/deleteBankCustomerById")
    public ResponseEntity<Void> deleteBankCustomerById(@RequestParam int id);


}
