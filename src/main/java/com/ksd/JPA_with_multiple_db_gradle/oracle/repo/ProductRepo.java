package com.ksd.JPA_with_multiple_db_gradle.oracle.repo;

import com.ksd.JPA_with_multiple_db_gradle.oracle.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
}
