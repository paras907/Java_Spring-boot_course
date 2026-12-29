package core.concepts;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ConceptMain
{
    static void main() {

        System.out.println("concept main ");
        var context= new AnnotationConfigApplicationContext(AppConfig.class);
      //  ProductService bean = context.getBean(ProductService.class);
        TransferService transferService = context.getBean(TransferService.class);
        transferService.transfer();


    }
}
