package core.concepts;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class ProductService
{
    public ProductService() {
        System.out.println("Product service is created...");
    }
}
