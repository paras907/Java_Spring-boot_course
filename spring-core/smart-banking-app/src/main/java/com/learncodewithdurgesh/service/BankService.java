package com.learncodewithdurgesh.service;

import com.learncodewithdurgesh.config.BankTransaction;
import com.learncodewithdurgesh.model.BankAccount;
import com.learncodewithdurgesh.notification.NotificationService;
import com.learncodewithdurgesh.repository.AccountRepository;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
public class BankService {
    private final AccountRepository accountRepository;
    private final NotificationService notificationService;
    //    private final BankTransaction bankTransaction;
    private final ObjectProvider<BankTransaction> provider;

    public BankService(AccountRepository accountRepository, NotificationService notificationService, ObjectProvider<BankTransaction> provider) {
        this.accountRepository = accountRepository;
        this.notificationService = notificationService;
//        this.bankTransaction = bankTransaction;
        this.provider = provider;
        System.out.println("creating bank service object");


    }

    //account create logic
    public void createAccount(String holderName, String email, String accountNumber, BigDecimal initialBalance) {
        if (accountRepository.findById(accountNumber).isPresent() || accountRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Account Already Exists !");
        }

        var account = new BankAccount(accountNumber, email, holderName, initialBalance);
        accountRepository.save(account);
        notificationService.send("Account is created successfully | Account number : " + accountNumber);

    }

    public void deposit(String number, BigDecimal amount) {
        var bankTransaction = provider.getObject();
        bankTransaction.start();
        System.out.println(bankTransaction.getTransactionId());
        BankAccount account = getAccount(number);
        account.deposit(amount);
        accountRepository.save(account);
        notificationService.send("Rs. " + amount + " deposited successfully !");
        bankTransaction.commit();
    }

    public void withdraw(String number, BigDecimal amount) {
        BankAccount account = getAccount(number);
        account.withdraw(amount);
        accountRepository.save(account);
        notificationService.send("Rs. " + amount + " withdrawn successfully !");
    }

    public BigDecimal checkBalance(String accountNumber) {
        return getAccount(accountNumber).getBalance();
    }

    public List<BankAccount> getAllAccounts() {
        return accountRepository.findAll();

    }

    private BankAccount getAccount(String number) {
        return accountRepository.findById(number).orElseThrow(() -> new RuntimeException("Account not found with given accountnumber " + number));
    }
}
