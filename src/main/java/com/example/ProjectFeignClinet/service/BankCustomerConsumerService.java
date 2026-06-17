package com.example.ProjectFeignClinet.service;

import com.example.ProjectFeignClinet.consumer.BankConsumer;
import com.example.ProjectFeignClinet.consumer.BankCustomerConsumer;
import com.example.ProjectFeignClinet.model.Bank;
import com.example.ProjectFeignClinet.model.BankCustomer;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BankCustomerConsumerService {

    private final BankCustomerConsumer consumer;

    private final BankConsumer bankConsumer;

    BankCustomerConsumerService(BankCustomerConsumer consumer, BankConsumer bankConsumer){
        this.consumer = consumer;
        this.bankConsumer = bankConsumer;
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "getCustomerListFallback")
    public List<BankCustomer> getBankCustomerList(){
        List<BankCustomer> customerList = consumer.getListOfBankCustomer().getBody();
        return customerList;
    }

    public List<BankCustomer> getCustomerListFallback(Exception e) {
        List<BankCustomer>  customerList = new ArrayList<BankCustomer>();
        BankCustomer fallback = new BankCustomer();
        fallback.setId(-1);
        fallback.setName(" Circuit Breaker Open -> Services are not available -> "+e.getMessage());
        fallback.setBankName("Service unavailable");
        customerList.add(fallback);
        return customerList;
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "getCustomerByIdFallback")
    public Optional<BankCustomer> getCustomerById(int id){
        Optional<BankCustomer> customerData = consumer.getBankCustomerById(id).getBody();
        return customerData;
    }

    public Optional<BankCustomer> getCustomerByIdFallback(int id, Exception e) {
        BankCustomer fallback = new BankCustomer();
        fallback.setId(-1);
        fallback.setName(" Circuit Breaker Open -> Services are not available -> "+e.getMessage());
        fallback.setBankName("Service unavailable");
        return Optional.of(fallback);
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "saveCustomerFallback")
    public BankCustomer saveCustomerBankData(BankCustomer bankCustomer){
        BankCustomer customerSavedData = consumer.saveBankCustomer(bankCustomer).getBody();
        return customerSavedData;
    }

    public BankCustomer saveCustomerFallback(BankCustomer bankCustomer, Exception e) {
        BankCustomer fallback = new BankCustomer();
        fallback.setId(-1);
        fallback.setName(" Circuit Breaker Open -> Services are not available -> "+e.getMessage());
        fallback.setBankName("Service unavailable");
        return fallback;
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "updateCustomerFallback")
    public BankCustomer updateCustomerBankData(BankCustomer bankCustomer){
        BankCustomer updatedCustomer = consumer.updateBankCustomer(bankCustomer).getBody();
        return updatedCustomer;
    }

    public BankCustomer updateCustomerFallback(BankCustomer bankCustomer, Exception e) {
        BankCustomer fallback = new BankCustomer();
        fallback.setId(-1);
        fallback.setName(" Circuit Breaker Open -> Services are not available -> "+e.getMessage());
        fallback.setBankName("Service unavailable");
        return fallback;
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "deleteCustomerFallback")
    public void  deleteCustomerBankDataById(int id) {
        consumer.deleteBankCustomerById(id);
    }

    public void deleteCustomerFallback(int id, Exception e) {
        System.out.println(" Service Not Available Delete failed for id : " + id);
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "getBankListFallback")
    public List<Bank> getBankDataList(){
        List<Bank> bankList = bankConsumer.getBankList().getBody();
        return bankList;
    }

    public List<Bank> getBankListFallback(Exception e) {
        List<Bank>  bankList = new ArrayList<Bank>();
        Bank fallback = new Bank();
        fallback.setId(-1);
        fallback.setName(" Circuit Breaker Open -> Services are not available -> "+e.getMessage());
        fallback.setAddress(" sorry not Available");
        bankList.add(fallback);
        return bankList;
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "getBankByIdFallback")
    public Optional<Bank> getBankDataById(int id){
        Optional<Bank> bankData = bankConsumer.getBankById(id).getBody();
        return bankData;
    }

    public Optional<Bank> getBankByIdFallback(int id, Exception e) {
        Bank fallback = new Bank();
        fallback.setId(-1);
        fallback.setName(" Circuit Breaker Open -> Services are not available -> "+e.getMessage());
        fallback.setAddress(" sorry not Available");
        return Optional.of(fallback);
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "saveBankFallback")
    public Bank saveBankData(Bank bank){
        Bank bankData = bankConsumer.saveBank(bank).getBody();
        return bankData;
    }

    public Bank saveBankFallback(Bank bank, Exception e) {
        Bank fallback = new Bank();
        fallback.setId(-1);
        fallback.setName(" Circuit Breaker Open -> Services are not available -> "+e.getMessage());
        fallback.setAddress(" sorry not Available");
        return fallback;
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "updateBankFallback")
    public Bank updateBankData(Bank bank){
        Bank updatedRes = bankConsumer.updateBank(bank).getBody();
        return updatedRes;
    }

    public Bank updateBankFallback(Bank bank, Exception e) {
        Bank fallback = new Bank();
        fallback.setId(-1);
        fallback.setName(" Circuit Breaker Open -> Services are not available -> "+e.getMessage());
        fallback.setAddress(" sorry not Available");
        return fallback;
    }

    @CircuitBreaker(name = "bankCustomerService" , fallbackMethod = "deleteBankFallback")
    public void deleteBankId(int id){
        bankConsumer.deleteById(id);
    }


    public void deleteBankFallback(int id, Exception e) {
        System.out.println("Bank delete failed for id: " + id);
    }

}
