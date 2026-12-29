package org.yearup.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private int productId;

    @NotBlank(message = "Product name is required")
    @Column(name = "name")
    private String name;

    @NotNull(message = "Product price is required")
    @DecimalMin(value = "0.0", inclusive = true)
    @Column(name = "price")
    private BigDecimal price;

    @Positive(message = "Category ID must be greater than zero")
    @Column(name = "category_id")
    private int categoryId;

    @Column(name = "description")
    private String description;

    @Column(name = "subcategory")
    private String subCategory;

    @Min(value = 0, message = "Stock cannot be negative")
    @Column(name = "stock")
    private int stock;

    @Column(name = "featured")
    private boolean isFeatured;

    @Column(name = "image_url")
    private String imageUrl;

    // Default constructor required by JPA
