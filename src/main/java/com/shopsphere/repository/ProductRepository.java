package com.shopsphere.repository;

import com.shopsphere.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Pehle se jo tumne banaya tha (Sirf naam se search karne ke liye)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Category wise products lane ke liye (Jo tumne banaya tha)
    List<Product> findByCategory_Id(Long categoryId);

    // 🔥 NEW: Advance Search - Jo Name aur Description dono me search karega (Case-Insensitive)
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchProducts(@Param("keyword") String keyword);
}