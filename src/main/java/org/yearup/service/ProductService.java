package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProductService
{
    private final ProductRepository productRepository;

    // Constructor injection
    public ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    // Search products using optional filters
    public List<Product> search(
            Integer categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String subCategory)
    {
        // Get products by category or get all products
        List<Product> products = categoryId != null
                ? productRepository.findByCategoryId(categoryId)
                : productRepository.findAll();

        // Apply search filters
        return products.stream()
                .filter(product ->
                        minPrice == null ||
                                product.getPrice().compareTo(minPrice) >= 0)

                .filter(product ->
                        maxPrice == null ||
                                product.getPrice().compareTo(maxPrice) <= 0)

                .filter(product ->
                        subCategory == null ||
                                subCategory.isBlank() ||
                                subCategory.equalsIgnoreCase(
                                        product.getSubCategory()))

                .toList();
    }

    // Get products belonging to a category
    public List<Product> listByCategoryId(int categoryId)
    {
        return productRepository.findByCategoryId(categoryId);
    }

    // Get a single product by ID
    public Product getById(int productId)
    {
        return productRepository.findById(productId)
                .orElse(null);
    }

    // Create a new product
    public Product create(Product product)
    {
        // Set ID to 0 so the database can generate a new ID
        product.setProductId(0);

        return productRepository.save(product);
    }

    // Update an existing product
    public Product update(int productId, Product product)
    {
        // Find the existing product
        Product existing = productRepository.findById(productId)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Product not found with ID: " + productId));

        // Update product information
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setCategoryId(product.getCategoryId());
        existing.setDescription(product.getDescription());
        existing.setSubCategory(product.getSubCategory());
        existing.setFeatured(product.isFeatured());
        existing.setImageUrl(product.getImageUrl());

        // Save updated product
        return productRepository.save(existing);
    }

    // Delete a product
    public void delete(int productId)
    {
        // Check whether the product exists
        if (!productRepository.existsById(productId))
        {
            throw new NoSuchElementException(
                    "Product not found with ID: " + productId);
        }

        // Delete the product
        productRepository.deleteById(productId);
    }
}