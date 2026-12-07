package com.shopmanager.controller;

import com.shopmanager.model.Product;
import com.shopmanager.service.ShopService;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ShopController {
    private final ShopService shopService;

    public ShopController(ShopService shopService) {
        this.shopService = shopService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("products", shopService.getProducts());
        model.addAttribute("recentSales", shopService.getRecentSales());
        model.addAttribute("bestSellers", shopService.getBestSellers());
        model.addAttribute("todayRevenue", shopService.getTodayRevenue());
        model.addAttribute("todayProfit", shopService.getTodayProfit());
        model.addAttribute("productForm", new Product());
        model.addAttribute("currency", "৳");
        return "dashboard";
    }

    @PostMapping("/products")
    public String addProduct(@Valid @ModelAttribute("productForm") Product product, BindingResult bindingResult, RedirectAttributes redirectAttributes, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("products", shopService.getProducts());
            model.addAttribute("recentSales", shopService.getRecentSales());
            model.addAttribute("bestSellers", shopService.getBestSellers());
            model.addAttribute("todayRevenue", shopService.getTodayRevenue());
            model.addAttribute("todayProfit", shopService.getTodayProfit());
            model.addAttribute("currency", "৳");
            return "dashboard";
        }
        shopService.addProduct(product);
        redirectAttributes.addFlashAttribute("success", "Product added successfully.");
        return "redirect:/";
    }

    @PostMapping("/products/{id}/stock")
    public String addStock(@PathVariable Long id, @RequestParam int amount, RedirectAttributes redirectAttributes) {
        try {
            shopService.updateStock(id, amount);
            redirectAttributes.addFlashAttribute("success", "Stock updated successfully.");
        } catch (IllegalArgumentException | ArithmeticException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/sales")
    public String recordSale(@RequestParam Long productId, @RequestParam int quantity, RedirectAttributes redirectAttributes) {
        try {
            shopService.recordSale(productId, quantity);
            redirectAttributes.addFlashAttribute("success", "Sale recorded and stock updated.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/";
    }
}
