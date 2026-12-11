//package kh.edu.istad.restfulapi.repository;
//
//import kh.edu.istad.restfulapi.model.Product;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//
//import java.util.List;
//
//public interface ProductRepository extends JpaRepository<Product, Integer> {
//    @Query(
//            nativeQuery = true
//            value = """
//                       SELECT *
//                       FROM m1_products
//                       WHERE is_available = true AND quantity > 0
//                     """
//    )
// List<Product> findAvailableProductsUsingSQL();
//    // JPQL
//    @Query("""
//        SELECT obj
//        FROM Product obj
//        WHERE obj.isAvailable = true AND obj.quantity > 0
//""")
//    List<Product> findProductsUsingSQL();
//
//
//}
package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Native SQL
    @Query(
            value = """
                    SELECT *
                    FROM m1_products
                    WHERE is_available = ?1 AND quantity > ?2
                    """,
            nativeQuery = true
    )
    List<Product> findAvailableProductsUsingSQL(boolean isAvailable , Integer quantity);


    // JPQL
    @Query("""
            SELECT obj
            FROM Product obj
            WHERE obj.isAvailable = :isAvailable AND obj.quantity > :quantity
            """)
    List<Product> findProductsUsingJPQL(boolean isAvailable , Integer quantity);

}
