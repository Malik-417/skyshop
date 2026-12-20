package org.skypro.skyshop.service;

import org.skypro.skyshop.category.ProductCategory;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        initTestData();
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    public Collection<Searchable> getAllSearchables() {
        List<Searchable> searchables = new ArrayList<>();
        searchables.addAll(products.values());
        searchables.addAll(articles.values());
        return searchables;
    }

    private void initTestData() {
        Product milk = new SimpleProduct(UUID.randomUUID(), "Молоко", 80, ProductCategory.FOOD);
        Product soap = new SimpleProduct(UUID.randomUUID(), "Мыло", 60, ProductCategory.BEAUTY);
        Product cheese = new DiscountedProduct(UUID.randomUUID(), "Сыр", ProductCategory.FOOD, 300, 20);
        Product bread = new SimpleProduct(UUID.randomUUID(), "Хлеб", 50, ProductCategory.FOOD);
        Product chocolate = new DiscountedProduct(UUID.randomUUID(), "Шоколад", ProductCategory.FOOD, 120, 15);
        Product salt = new FixPriceProduct(UUID.randomUUID(), "Соль", ProductCategory.FOOD);

        products.put(milk.getId(), milk);
        products.put(soap.getId(), soap);
        products.put(cheese.getId(), cheese);
        products.put(bread.getId(), bread);
        products.put(chocolate.getId(), chocolate);
        products.put(salt.getId(), salt);

        Article article1 = new Article(UUID.randomUUID(), "Польза молока", "Молоко содержит кальций и витамины.");
        Article article2 = new Article(UUID.randomUUID(), "Как выбрать мыло", "Смотрите на состав и pH.");
        Article article3 = new Article(UUID.randomUUID(), "Как выбрать сыр", "Смотрите на состав и pH.");

        articles.put(article1.getId(), article1);
        articles.put(article2.getId(), article2);
        articles.put(article3.getId(), article3);
    }
}
