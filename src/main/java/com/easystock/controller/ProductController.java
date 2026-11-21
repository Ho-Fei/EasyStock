
package com.easystock.controller;

import com.easystock.model.Brand;
import com.easystock.model.Product;
import com.easystock.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Display products with search, filtering and pagination
    @GetMapping("/products")
    public String products(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(required = false) Long brandId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "productName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,
            Model model) {

        // Validate sorting fields
        if (!sortBy.equals("productName")
                && !sortBy.equals("price")
                && !sortBy.equals("createdAt")) {
            sortBy = "productName";
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Product> productPage =
                productService.searchProducts(
                        name, brandId, pageable);

        model.addAttribute("products", productPage);
        model.addAttribute("brands", productService.getAllBrands());
        model.addAttribute("name", name);
        model.addAttribute("brandId", brandId);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);

        return "products";
    }

    // Display Add Product form
    @GetMapping("/products/add")
    public String addProductForm(Model model) {

        model.addAttribute("product", new Product());
        model.addAttribute("brands", productService.getAllBrands());

        return "add-product";
    }

    // Process Add Product form
    @PostMapping("/products/add")
    public String saveProduct(
            @Valid @ModelAttribute("product") Product product,
            BindingResult result,
            @RequestParam(required = false) Long brandId,
            Model model) {

        // Validate selected brand
        if (brandId == null) {
            result.rejectValue(
                    "brand",
                    "brand.required",
                    "Please select a brand");
        } else {
            try {
                Brand brand = productService.getBrandById(brandId);
                product.setBrand(brand);
            } catch (RuntimeException ex) {
                result.rejectValue(
                        "brand",
                        "brand.invalid",
                        "Please select a valid brand");
            }
        }

        if (result.hasErrors()) {
            model.addAttribute("brands", productService.getAllBrands());
            return "add-product";
        }

        productService.saveProduct(product);

        return "redirect:/products";
    }
}
