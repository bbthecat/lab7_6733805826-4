package com.example.demo.strategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DiscountContext {

    private final NoDiscountStrategy noDiscountStrategy;
    private final StudentDiscountStrategy studentDiscountStrategy;
    private final SeasonalSaleStrategy seasonalSaleStrategy;

    @Autowired
    public DiscountContext(NoDiscountStrategy noDiscountStrategy,
                           StudentDiscountStrategy studentDiscountStrategy,
                           SeasonalSaleStrategy seasonalSaleStrategy) {
        this.noDiscountStrategy = noDiscountStrategy;
        this.studentDiscountStrategy = studentDiscountStrategy;
        this.seasonalSaleStrategy = seasonalSaleStrategy;
    }

    public double calculateNetPrice(double price, String discountType) {
        if (price <= 0) return 0;
        if (discountType == null || discountType.trim().isEmpty()) return price;

        DiscountStrategy strategy;
        switch (discountType.toUpperCase()) {
            case "STUDENT":
                strategy = studentDiscountStrategy;
                break;
            case "SEASONAL":
                strategy = seasonalSaleStrategy;
                break;
            case "NONE":
            default:
                strategy = noDiscountStrategy;
                break;
        }
        return strategy.calculateDiscount(price);
    }
}
