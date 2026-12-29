package com.learncodewithdurgesh.service;


public interface BankService {

    void deposit(double amount);

    void withdraw(double amount);

    void transfer(double amount);

    double getBalance();
}



