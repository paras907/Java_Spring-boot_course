package com.learncodewithdurgesh.ui;

import com.learncodewithdurgesh.model.BankAccount;
import com.learncodewithdurgesh.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

@Component
@Lazy
public class BankingConsole {
    private final BankService bankService;

    public BankingConsole(BankService bankService) {
        this.bankService = bankService;
        System.out.println("+++++++++ Creating bank console ++++++++");
    }

    public void start() {
        var scanner = new Scanner(System.in);
        while (true) {
            System.out.println("""
                                        ================================
                                        SMART BANKING SYSTEM
                                        ================================
                                        Choose the option
                                        1. Create Account                    
                                        2. Deposit Money                    
                                        3. Withdraw Money                    
                                        4. Check Balance                    
                                        5. View All Account
                                        6. Exit
                    """);

            System.out.println("Enter you choice :");
            String choice = scanner.nextLine();
            try {

                switch (choice) {
                    case "1" -> {

                        System.out.println("Enter account number : ");
                        String number = scanner.nextLine();
                        System.out.println("Enter your name : ");
                        String name = scanner.nextLine();
                        System.out.println("Enter your email id : ");
                        String email = scanner.nextLine();
                        System.out.println("What should be the initial balance:");
                        BigDecimal initialBalance = new BigDecimal(scanner.nextLine());
                        System.out.println("Creating your account ....");
                        Thread.sleep(5000);
                        bankService.createAccount(name, email, number, initialBalance);
                        System.out.println("Done....");


                    }
                    case "2" -> {

                        System.out.println("Enter you account number: ");
                        String number = scanner.nextLine();
                        System.out.println("Enter the amount to be deposit: ");
                        BigDecimal amount = new BigDecimal(scanner.nextLine());
                        bankService.deposit(number, amount);
                        System.out.println("Done...");
                    }
                    case "3" -> {
                        System.out.println("Enter you account number: ");
                        String number = scanner.nextLine();
                        System.out.println("Enter the amount to be deposit: ");
                        BigDecimal amount = new BigDecimal(scanner.nextLine());
                        bankService.withdraw(number, amount);
                        System.out.println("Done....");
                    }
                    case "4" -> {
                        System.out.println("Enter you account number: ");
                        String number = scanner.nextLine();
                        BigDecimal bigDecimal = bankService.checkBalance(number);
                        System.out.println("Balance is " + bigDecimal);
                    }
                    case "5" -> {
                        List<BankAccount> allAccounts = bankService.getAllAccounts();
                        allAccounts.forEach(System.out::println);
                    }
                    case "6" -> {
                        System.out.println("Thankyou for using SMART BANKING SERVICES");
                       return;
                    }
                    default -> {
                        System.out.println("Invalid choice !!");
                    }


                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
