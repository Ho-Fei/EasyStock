
package com.easystock.service;

import com.easystock.model.Brand;
import com.easystock.model.Product;
import com.easystock.repository.BrandRepository;
import com.easystock.repository.ProductRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final BrandRepository brandRepository;

    public ProductService(ProductRepository productRepository,
                          BrandRepository brandRepository) {
        this.productRepository = productRepository;
        this.brandRepository = brandRepository;
    }

    // Retrieve all products with pagination and sorting
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    // Retrieve all brands
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    // Retrieve a brand by ID
    public Brand getBrandById(Long id) {
        return brandRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Brand not found"));
    }

    // Save a new product
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Retrieve a product by ID
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));
    }

    // Search products by name and brand
    public Page<Product> searchProducts(
            String name,
            Long brandId,
            Pageable pageable) {

        if (brandId != null && name != null && !name.isBlank()) {
            return productRepository
                    .findByProductNameContainingIgnoreCaseAndBrand_BrandId(
                            name, brandId, pageable);
        }

        if (brandId != null) {
            return productRepository
                    .findByBrand_BrandId(brandId, pageable);
        }

        if (name != null && !name.isBlank()) {
            return productRepository
                    .findByProductNameContainingIgnoreCase(
                            name, pageable);
        }

        return productRepository.findAll(pageable);
    }
}
