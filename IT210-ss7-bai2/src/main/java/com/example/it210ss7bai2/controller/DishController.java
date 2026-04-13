package com.example.it210ss7bai2.controller;


import com.example.it210ss7bai2.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dish")
public class DishController {

    @ModelAttribute("categories")
    public List<String> getCategories() {
        return List.of("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }


    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "add";
    }


    @GetMapping("/edit")
    public String editForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "edit";
    }

    @GetMapping("/search")
    public String searchForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "search";
    }
}