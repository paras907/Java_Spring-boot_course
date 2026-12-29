package core.concepts;

import org.springframework.stereotype.Component;

@Component
public class TransferService {
    private  final AccountService accountService;
    private  final TransactionService transactionService;

    public TransferService(AccountService accountService, TransactionService transactionService) {
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    //logic
    public void transfer(){
        this.accountService.debit();
        this.transactionService.record();
    }
}
