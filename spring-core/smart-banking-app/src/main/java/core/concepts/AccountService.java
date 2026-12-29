package core.concepts;

import org.springframework.stereotype.Component;

@Component
public class AccountService
{
//    private  final TransactionService transactionService;
//
//    //auto injection
//    public AccountService(TransactionService transactionService) {
//        this.transactionService = transactionService;
//    }

    public void debit(){
        System.out.println("Account Debited");
    }
}
