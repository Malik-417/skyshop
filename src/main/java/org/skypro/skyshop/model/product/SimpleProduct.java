package org.skypro.skyshop.model.product;

import org.skypro.skyshop.category.ProductCategory;

import java.util.UUID;

public class SimpleProduct extends Product {
    private final int price;

    public SimpleProduct(UUID id, String name, int price, ProductCategory category) {
        super(id, name, category);
        if (price <= 0) {
            throw new IllegalArgumentException("Цена товара должна быть больше нуля");
        }
        this.price = price;
    }

    @Override
    public int getPrice() {
        return price;
    }
}