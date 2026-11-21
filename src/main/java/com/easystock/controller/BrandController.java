
package com.easystock.controller;

import com.easystock.model.Brand;
import com.easystock.repository.BrandRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BrandController {

    private final BrandRepository brandRepository;

    public BrandController(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    // Display brands
    @GetMapping("/brands")
    public String brands(Model model) {
        model.addAttribute("brands", brandRepository.findAll());
        model.addAttribute("brand", new Brand());

        return "brands";
    }

    // Add a new brand
    @PostMapping("/brands/add")
    public String addBrand(@ModelAttribute Brand brand) {

        if (brand.getBrandName() != null
                && !brand.getBrandName().isBlank()
                && !brandRepository.findByBrandNameIgnoreCase(
                        brand.getBrandName().trim()).isPresent()) {

            brand.setBrandName(brand.getBrandName().trim());
            brandRepository.save(brand);
        }

        return "redirect:/brands";
    }
}
