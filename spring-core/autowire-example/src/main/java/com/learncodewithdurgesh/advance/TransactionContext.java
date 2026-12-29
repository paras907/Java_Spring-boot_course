package com.learncodewithdurgesh.advance;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class TransactionContext {
    public TransactionContext() {
        System.out.println("New transaction context : ");
    }
    public void startTransaction()
    {
        System.out.println("Transaction started: "+this );
    }
}
