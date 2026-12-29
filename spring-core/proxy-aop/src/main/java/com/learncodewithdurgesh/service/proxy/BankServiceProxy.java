package com.learncodewithdurgesh.service.proxy;

import com.learncodewithdurgesh.service.BankService;

public class BankServiceProxy implements BankService {

    private  final BankService bankService;

    public BankServiceProxy(BankService bankService) {
        this.bankService = bankService;
    }

    @Override
    public void deposit(double amount) {
        //before actual method call:
        System.out.println("Before Deposit");
        //client target object call
        this.bankService.deposit(amount);
        //after actual method call
        System.out.println("After depsited");

    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Before withdraw");
        this.bankService.withdraw(amount);
        System.out.println("After withdraw");
    }

    @Override
    public void transfer(double amount) {
        System.out.println("Before transfer");
        this.bankService.transfer(amount);
        System.out.println("After transfer");
    }

    @Override
    public double getBalance() {
        return 0;
    }
}
