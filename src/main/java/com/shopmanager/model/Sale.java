package com.shopmanager.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sales")
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private int quantity;
    private BigDecimal unitSellingPrice;
    private BigDecimal unitBuyingPrice;
    private LocalDateTime soldAt;

    public Sale() {
    }

    public Sale(Product product, int quantity, BigDecimal unitSellingPrice, BigDecimal unitBuyingPrice, LocalDateTime soldAt) {
        this.product = product;
        this.quantity = quantity;
        this.unitSellingPrice = unitSellingPrice;
        this.unitBuyingPrice = unitBuyingPrice;
        this.soldAt = soldAt;
    }

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitSellingPrice() {
        return unitSellingPrice;
    }

    public BigDecimal getUnitBuyingPrice() {
        return unitBuyingPrice;
    }

    public LocalDateTime getSoldAt() {
        return soldAt;
    }
}
