package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    // Test Native SQL
    @Test
    void testFindAvailableProductsUsingSQL() {

        System.out.println("===== NATIVE SQL =====");

        List<Product> products =
                productRepository.findAvailableProductsUsingSQL(true, 0);

        System.out.println("Total products: " + products.size());

        products.forEach(product -> {
            System.out.println("Product: " + product.getName());
            System.out.println("Quantity: " + product.getQuantity());
            System.out.println("--------------------------");
        });
    }

    // Test JPQL
    @Test
    void testFindProductsUsingJPQL() {

        System.out.println("===== JPQL =====");

        List<Product> products =
                productRepository.findProductsUsingJPQL(true, 0);

        System.out.println("Total products: " + products.size());

        products.forEach(product -> {
            System.out.println("Product: " + product.getName());
            System.out.println("Quantity: " + product.getQuantity());
            System.out.println("--------------------------");
        });
    }
}