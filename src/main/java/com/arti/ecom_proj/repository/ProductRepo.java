package com.arti.ecom_proj.repository;

import com.arti.ecom_proj.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
//    JPQL-JPA Query Language- similar to SQL
    //here we use class against mysql that uses table
    //and also here we use field name istead of column name
    // SELECT * from product_Table where product_name Like '%search term%'; --in MYSQL
    @Query("SELECT p from Product p where "+"LOWER(p.name) Like LOWER(CONCAT('%',: keyword, '%')) OR " +
    "LOWER(p.description) LIKE LOWER(CONCAT('%',:keyword,'%')) OR "+
    "LOWER(p.brand) LIKE LOWER(CONCAT('%',:keyword,'%')) OR "+
    "LOWER(p.category) LIKE LOWER(CONCAT('%',:keyword,'%'))")
    List<Product> searchProducts(String keyword);
}
