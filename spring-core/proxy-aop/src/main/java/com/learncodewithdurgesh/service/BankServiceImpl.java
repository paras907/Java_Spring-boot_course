package com.learncodewithdurgesh.service;

import org.springframework.stereotype.Service;

@Service
public class BankServiceImpl implements BankService {
    @Override
    public void deposit(double amount) {
        System.out.println("Amount deposited : " + amount);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdrawing ₹" + amount);
    }

    public void transfer(double amount) {
        System.out.println("Transferring ₹" + amount);
    }

    @Override
    public double getBalance() {
//        if(2<5)
//            throw new RuntimeException("test");
        System.out.println("Calling actual method getBalance()");
        return 199;
    }
}
