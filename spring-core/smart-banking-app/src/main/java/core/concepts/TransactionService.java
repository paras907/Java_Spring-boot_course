package core.concepts;

import org.springframework.stereotype.Component;

@Component
public class TransactionService {
//    private  final AccountService accountService;
//
//    public TransactionService(AccountService accountService) {
//        this.accountService = accountService;
//    }

    public void record(){
        System.out.println("Transaction recored");
    }
}
