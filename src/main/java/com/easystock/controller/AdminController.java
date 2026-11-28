package com.easystock.controller;

import com.easystock.model.Product;
import com.easystock.model.ProductEditForm;
import com.easystock.model.Role;
import com.easystock.model.User;
import com.easystock.service.ProductService;
import com.easystock.repository.UserRepository;

import jakarta.validation.Valid;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final ProductService productService;

    public AdminController(
            UserRepository userRepository,
            ProductService productService) {
        this.userRepository = userRepository;
        this.productService = productService;
    }

    // Admin dashboard
    @GetMapping
    public String dashboard(Model model) {

        model.addAttribute("users", userRepository.findAll());

        model.addAttribute(
                "products",
                productService.getAllProducts(
                        PageRequest.of(0, 10, Sort.by("productName").ascending())
                )
        );

        model.addAttribute("totalUsers", userRepository.count());

        model.addAttribute(
                "totalProducts",
                productService.getAllProducts(
                        PageRequest.of(0, 1000)
                ).getTotalElements()
        );

        return "admin/dashboard";
    }

    // Display product edit form
    @GetMapping("/products/{id}/edit")
    public String showEditProductForm(
            @PathVariable Long id,
            Model model) {

        Product product = productService.getProductById(id);

        ProductEditForm form = new ProductEditForm();
        form.setProductName(product.getProductName());
        form.setPrice(product.getPrice());
        form.setBrandId(product.getBrand().getBrandId());

        model.addAttribute("productEditForm", form);
        model.addAttribute("brands", productService.getAllBrands());
        model.addAttribute("productId", id);

        return "admin/edit-product";
    }

    // Save edited product
    @PostMapping("/products/{id}/edit")
    public String updateProduct(
            @PathVariable Long id,
            @Valid @ModelAttribute("productEditForm") ProductEditForm form,
            BindingResult result,
            Model model) {

        if (form.getBrandId() != null) {
            try {
                productService.getBrandById(form.getBrandId());
            } catch (RuntimeException ex) {
                result.rejectValue(
                        "brandId",
                        "brand.invalid",
                        "Please select a valid brand"
                );
            }
        }

        if (result.hasErrors()) {
            model.addAttribute("brands", productService.getAllBrands());
            model.addAttribute("productId", id);
            return "admin/edit-product";
        }

        Product product = productService.getProductById(id);

        product.setProductName(form.getProductName());
        product.setPrice(form.getPrice());
        product.setBrand(productService.getBrandById(form.getBrandId()));

        productService.saveProduct(product);

        return "redirect:/admin?updated";
    }

    // Delete product
    @PostMapping("/products/{id}/delete")
    public String deleteProduct(@PathVariable Long id) {

        Product product = productService.getProductById(id);
        productService.deleteProduct(product);

        return "redirect:/admin?deleted";
    }

    // Change a user's role
    @PostMapping("/users/{id}/role")
    public String updateUserRole(
            @PathVariable Long id,
            @RequestParam("role") Role newRole,
            Authentication authentication) {

        User user = userRepository.findById(id).orElse(null);

        if (user == null) {
            return "redirect:/admin?roleError=notfound";
        }

        // Prevent an admin from changing their own role
        if (user.getEmail().equals(authentication.getName())) {
            return "redirect:/admin?roleError=self";
        }

        // Prevent removing the last administrator
        if (user.getRole() == Role.ADMIN && newRole != Role.ADMIN) {

            long adminCount = userRepository.findAll()
                    .stream()
                    .filter(existingUser -> existingUser.getRole() == Role.ADMIN)
                    .count();

            if (adminCount <= 1) {
                return "redirect:/admin?roleError=lastadmin";
            }
        }

        user.setRole(newRole);
        userRepository.save(user);

        return "redirect:/admin?roleUpdated";
    }
}
