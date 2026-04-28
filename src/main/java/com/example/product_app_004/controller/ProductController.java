package com.example.product_app_004.controller;

import com.example.product_app_004.model.entity.Product;
import com.example.product_app_004.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {
    @Autowired
    private ProductService service;

    // hiẹn thị ds + phan trang
    @GetMapping("/")
    public String viewList(Model model,
                           @RequestParam(defaultValue = "")String keyword,
                           @RequestParam(defaultValue = "0")int page,
                           @RequestParam(defaultValue = "productName")String sortField,
                           @RequestParam(defaultValue = "asc")String sortDir){
        Page<Product> productPage=service.getAll(keyword,page,sortField,sortDir);
        model.addAttribute("list",productPage.getContent());
        model.addAttribute("currentPage",page);
        model.addAttribute("totalPages",productPage.getTotalPages());
        model.addAttribute("keyword",keyword);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        return "product-list";
    }

    // form thêm
    @GetMapping("/add")
    public String formAdd(Model model){
        model.addAttribute("product", new Product());
        return "product-form";
    }

    // them+ sửa
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Product product, BindingResult result){
        if(result.hasErrors()){
            return "product-form";
        }
        service.save(product);
        return "redirect:/";
    }

    // form suaw
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("product", service.getById(id));
        return "product-form";
    }

    // xoa sp
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/";
    }
}
