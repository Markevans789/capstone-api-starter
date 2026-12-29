package org.yearup.models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ShoppingCartItem
{
    private Product product = null;
    private int quantity = 1;
    private BigDecimal discountPercent = BigDecimal.ZERO;

    // Default constructor
    public ShoppingCartItem()
    {
    }

    // Constructor with product and quantity
    public ShoppingCartItem(Product product, int quantity)
    {
        setProduct(product);
        setQuantity(quantity);
    }

    // Get product
    public Product getProduct()
    {
        return product;
    }

    // Set product
    public void setProduct(Product product)
    {
        this.product = product;
    }

    // Get quantity
    public int getQuantity()
    {
        return quantity;
    }

    // Set quantity
    public void setQuantity(int quantity)
    {
        if (quantity < 1)
        {
            throw new IllegalArgumentException(
                    "Quantity must be at least 1"
            );
        }

        this.quantity = quantity;
    }

    // Get discount percentage
    public BigDecimal getDiscountPercent()
    {
        return discountPercent;
    }

    // Set discount percentage
    public void setDiscountPercent(BigDecimal discountPercent)
    {
        if (discountPercent == null)
        {
            this.discountPercent = BigDecimal.ZERO;
            return;
        }

        if (discountPercent.compareTo(BigDecimal.ZERO) < 0 ||
                discountPercent.compareTo(BigDecimal.ONE) > 0)
        {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 1"
            );
        }

        this.discountPercent = discountPercent;
    }

    // Get product ID
    @JsonIgnore
    public int getProductId()
    {
        if (product == null)
        {
            throw new IllegalStateException(
                    "Shopping cart item does not have a product"
            );
        }

        return product.getProductId();
    }

    // Calculate total price for this item
    public BigDecimal getLineTotal()
    {
        if (product == null || product.getPrice() == null)
        {
            throw new IllegalStateException(
                    "Product and product price are required"
            );
        }

        // Get product price
        BigDecimal basePrice = product.getPrice();

        // Multiply price by quantity
        BigDecimal subTotal = basePrice.multiply(
                BigDecimal.valueOf(quantity)
        );

        // Calculate discount amount
        BigDecimal discountAmount = subTotal.multiply(
                discountPercent
        );

        // Subtract discount from subtotal
        return subTotal.subtract(discountAmount)
                .setScale(2, RoundingMode.HALF_UP);
    }
}