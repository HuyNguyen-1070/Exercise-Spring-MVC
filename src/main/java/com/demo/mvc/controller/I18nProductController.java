package com.demo.mvc.controller;

import com.demo.mvc.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.util.StringUtils; // Cần import này

import java.util.List;

@Controller
public class I18nProductController {

    private final ProductRepository productRepository;

    public I18nProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/i18n-products")
    public String i18nProducts(
            @RequestParam(defaultValue = "VI") String lang,
            @RequestParam(required = false) String keyword, // Thêm tham số keyword
            Model model) {

        List<Object[]> rows;

        // Xử lý tìm kiếm
        if (StringUtils.hasText(keyword)) {
            rows = productRepository.searchProductsByLanguageAndKeyword(lang, keyword);
            model.addAttribute("keyword", keyword);
        } else {
            rows = productRepository.findProductsByLanguage(lang);
        }

        model.addAttribute("lang", lang);
        model.addAttribute("rows", rows);

        return "i18n_products";
    }
}