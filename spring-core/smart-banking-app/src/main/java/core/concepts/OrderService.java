package core.concepts;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService
{
    private  final ProductService productService;

    //constructor automatically spring mein injection hojayega: constructor injection
    public OrderService(@Autowired ProductService productService) {
        this.productService = productService;
        System.out.println("order service is created");
    }
}
