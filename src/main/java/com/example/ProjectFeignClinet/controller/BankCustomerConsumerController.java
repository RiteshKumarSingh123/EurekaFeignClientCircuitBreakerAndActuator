package com.example.ProjectFeignClinet.controller;

import com.example.ProjectFeignClinet.consumer.BankConsumer;
import com.example.ProjectFeignClinet.consumer.BankCustomerConsumer;
import com.example.ProjectFeignClinet.model.Bank;
import com.example.ProjectFeignClinet.model.BankCustomer;
import com.example.ProjectFeignClinet.service.BankCustomerConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/consumer")
public class BankCustomerConsumerController {

    private final BankCustomerConsumerService service;

    BankCustomerConsumerController(BankCustomerConsumerService service){
        this.service = service;
    }


    @GetMapping("/getBankCustomerList")
    public ResponseEntity<List<BankCustomer>>  getBankCustomerList(){
        List<BankCustomer> customerList = service.getBankCustomerList();
        return new ResponseEntity<List<BankCustomer>>(customerList, HttpStatus.OK);
    }

    @GetMapping("/getCustomerById")
    public ResponseEntity<Optional<BankCustomer>> getCustomerById(@RequestParam int id){
        Optional<BankCustomer> customerData = service.getCustomerById(id);
        return new ResponseEntity<Optional<BankCustomer>>(customerData, HttpStatus.OK);
    }

    @PostMapping("/saveCustomerBankData")
    public ResponseEntity<BankCustomer> saveCustomerBankData(@RequestBody BankCustomer bankCustomer){
        BankCustomer customerSavedData = service.saveCustomerBankData(bankCustomer);
        return new ResponseEntity<BankCustomer>(customerSavedData,HttpStatus.CREATED);
    }

    @PutMapping("/updateCustomerBankData")
    public ResponseEntity<BankCustomer> updateCustomerBankData(@RequestBody BankCustomer bankCustomer){
        BankCustomer updatedCustomer = service.updateCustomerBankData(bankCustomer);
        return new ResponseEntity<BankCustomer>(updatedCustomer,HttpStatus.OK);
    }

    @DeleteMapping("/deleteCustomerBankDataById")
    public ResponseEntity<Void> deleteCustomerBankDataById(@RequestParam int id){
        service.deleteCustomerBankDataById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/getBankDataList")
    public ResponseEntity<List<Bank>> getBankDataList(){
    List<Bank> bankList = service.getBankDataList();
    return new ResponseEntity<List<Bank>>(bankList,HttpStatus.OK);
    }

    @GetMapping("/getBankDataById")
    public ResponseEntity<Optional<Bank>> getBankDataById(@RequestParam int id){
        Optional<Bank> bankData = service.getBankDataById(id);
        return new ResponseEntity<Optional<Bank>>(bankData,HttpStatus.OK);
    }

    @PostMapping("/saveBankData")
    public ResponseEntity<Bank> saveBankData(@RequestBody Bank bank){
        Bank bankData = service.saveBankData(bank);
        return new ResponseEntity<Bank>(bankData,HttpStatus.CREATED);
    }

    @PutMapping("/updateBankData")
    public ResponseEntity<Bank> updateBankData(@RequestBody Bank bank){
        Bank updatedRes = service.updateBankData(bank);
        return new ResponseEntity<Bank>(updatedRes,HttpStatus.OK);
    }

    @DeleteMapping("/deleteBankId")
    public ResponseEntity<Void> deleteBankId(@RequestParam int id){
        service.deleteBankId(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
