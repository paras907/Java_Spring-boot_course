package com.learncodewithdurgesh;

import org.springframework.stereotype.Component;

@Component
public class AccountRepository {
    public AccountRepository() {
        System.out.println("AccountRepo created");
    }

    public void saveTransaction(long amount) {
        System.out.println("Transaction saved: " + amount);
    }
}
