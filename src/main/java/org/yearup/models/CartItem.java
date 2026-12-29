package org.yearup.models;

import jakarta.persistence.*;

@Entity
@Table(name = "shopping_cart")
public class CartItem
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private int cartItemId;

    @Column(name = "user_id", nullable = false)
    private int userId;

    @Column(name = "product_id", nullable = false)
    private int productId;

    @Column(name = "quantity", nullable = false)
    private int quantity = 1;

    // Default constructor required by JPA
    public CartItem()
    {
    }

    // Constructor for creating cart items
    public CartItem(int userId, int productId, int quantity)
    {
        this.userId = userId;
        this.productId = productId;
        setQuantity(quantity);
    }

    // Getters and Setters

    public int getCartItemId()
    {
        return cartItemId;
    }

    public void setCartItemId(int cartItemId)
    {
        this.cartItemId = cartItemId;
    }

    public int getUserId()
    {
        return userId;
    }

    public void setUserId(int userId)
    {
        this.userId = userId;
    }

    public int getProductId()
    {
        return productId;
    }

    public void setProductId(int productId)
    {
        this.productId = productId;
    }

    public int getQuantity()
    {
        return quantity;
    }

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
}
