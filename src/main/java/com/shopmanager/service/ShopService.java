package com.shopmanager.service;

import com.shopmanager.model.Product;
import com.shopmanager.model.Sale;
import com.shopmanager.repository.ProductRepository;
import com.shopmanager.repository.SaleRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShopService {
    private final ProductRepository productRepository;
    private final SaleRepository saleRepository;

    public ShopService(ProductRepository productRepository, SaleRepository saleRepository) {
        this.productRepository = productRepository;
        this.saleRepository = saleRepository;
    }

    public List<Product> getProducts() {
        return productRepository.findAllByOrderByNameAsc();
    }

    public List<Sale> getRecentSales() {
        return saleRepository.findTop10ByOrderBySoldAtDesc();
    }

    public BigDecimal getTodayRevenue() {
        LocalDate today = LocalDate.now();
        return saleRepository.totalRevenueBetween(today.atStartOfDay(), today.plusDays(1).atStartOfDay());
    }

    public BigDecimal getTodayProfit() {
        LocalDate today = LocalDate.now();
        return saleRepository.totalProfitBetween(today.atStartOfDay(), today.plusDays(1).atStartOfDay());
    }

    public List<Object[]> getBestSellers() {
        return saleRepository.findBestSellingProducts().stream().limit(3).toList();
    }

    @Transactional
    public void addProduct(Product product) {
        product.setName(product.getName().trim());
        productRepository.save(product);
    }

    @Transactional
    public void updateStock(Long productId, int amount) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new IllegalArgumentException("Product was not found"));
        if (amount < 1) {
            throw new IllegalArgumentException("Stock quantity must be at least 1");
        }
        product.setStock(Math.addExact(product.getStock(), amount));
        productRepository.save(product);
    }

    @Transactional
    public void recordSale(Long productId, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Sale quantity must be at least 1");
        }
        Product product = productRepository.findById(productId).orElseThrow(() -> new IllegalArgumentException("Product was not found"));
        if (product.getStock() < quantity) {
            throw new IllegalArgumentException("Not enough stock available for this sale");
        }
        saleRepository.save(new Sale(product, quantity, product.getSellingPrice(), product.getBuyingPrice(), LocalDateTime.now()));
        product.setStock(product.getStock() - quantity);
        productRepository.save(product);
    }
}
