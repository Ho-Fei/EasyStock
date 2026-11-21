
package com.easystock.repository;

import com.easystock.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Page<Product> findByProductNameContainingIgnoreCase(
            String productName, Pageable pageable);

    Page<Product> findByBrand_BrandId(
            Long brandId, Pageable pageable);

    Page<Product> findByProductNameContainingIgnoreCaseAndBrand_BrandId(
            String productName, Long brandId, Pageable pageable);
}
