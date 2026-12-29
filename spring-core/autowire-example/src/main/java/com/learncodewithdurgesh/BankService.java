package com.learncodewithdurgesh;


import com.learncodewithdurgesh.advance.TransactionContext;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class BankService {

    //    private final TransactionContext transactionContext;
    private final ObjectProvider<TransactionContext> transactionContextObjectProvider;
    private AccountRepository accountRepository;

    //field injection
//    @Autowired
    private NotificationService notificationService;
    //100 dependencies

//    @Autowired(required = false)
//    private  final AuditService auditService;

    //    private  final Optional<AuditService> auditService;
    private final ObjectProvider<AuditService> auditServiceObjectProvider;
    private final NotificationManager notificationManager;


    public BankService(ObjectProvider<AuditService> auditServiceObjectProvider, NotificationManager notificationManager, ObjectProvider<TransactionContext> contextProvider) {

        System.out.println("creating object");
        System.out.println(notificationService);
        this.auditServiceObjectProvider = auditServiceObjectProvider;
        this.notificationManager = notificationManager;
        this.transactionContextObjectProvider = contextProvider;
        //  notificationService.sendNotification("hey");
    }

    //@Autowired(required = false)
//    public BankService(AccountRepository accountRepository){
//        System.out.println("This is default constructor");
//        this.accountRepository=null;
//        this.notificationService=null;
//    }

    //This is main and single constructor
//    @Autowired
//    public BankService(AccountRepository accountRepository, NotificationService notificationService) {
//        this.accountRepository = accountRepository;
//        this.notificationService = notificationService;
//        System.out.println("BankService Created:");
//    }


    @Autowired
    public void setAccountRepository(AccountRepository accountRepository) {
        System.out.println("Setting accountrepo using setter method");
        this.accountRepository = accountRepository;
    }

    @Autowired
    public void configureNotification(@Qualifier("emailService") NotificationService notificationService) {
        System.out.println("Setting notification using setter method");
        this.notificationService = notificationService;
    }

    public void transferMoney(long amount) {

        var transactionContext = transactionContextObjectProvider.getIfAvailable();
        /*

        getObject()-- required bean obtain karega
        getIfAvailable()-- missing hone pr null
        getIfUnique()--
        ifAvailable()-- bean available hone pr action execute
        steam()
        orderedStream()



         */
        if (transactionContext == null) {
            throw new IllegalArgumentException("Transaction context not available");
        }

        transactionContext.startTransaction();
        System.out.println("Transferring money " + amount);
        accountRepository.saveTransaction(amount);
        notificationService.sendNotification("Money successfully transferred");
        notificationManager.sendNotificationToAllChannel("emailService", "This is message for all channel");

//        auditService.ifPresent(auditService1 -> {
//            auditService1.log("Audit message");
//        });
        auditServiceObjectProvider.ifAvailable(auditService -> {
            auditService.log("Hey this is testing");
        });
    }
}
