package com.learncodewithdurgesh.config;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
//@RequestScope
//@SessionScope
public class BankTransaction {

    private final String transactionId = UUID.randomUUID().toString();

    public BankTransaction() {
        System.out.println("Transaction Object Creating..");
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void start() {

        System.out.println("transaction started..");
        //desired code
    }

    public void commit() {
        //desired code
        System.out.println("transaction commited..");
    }
}
