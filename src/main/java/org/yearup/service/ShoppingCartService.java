package org.yearup.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.ShoppingCartRepository;

@Service
public class ShoppingCartService
{
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(
            ShoppingCartRepository shoppingCartRepository,
            ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    // GET: Retrieve shopping cart
    public ShoppingCart getByUserId(int userId)
    {
        if (userId <= 0)
        {
            throw new IllegalArgumentException("Invalid user ID");
        }

        // TODO: Retrieve cart items from the repository.
        // This depends on your ShoppingCartRepository methods.
        throw new UnsupportedOperationException(
                "Cart retrieval has not been implemented yet");
    }

    // POST: Add a product
    @Transactional
    public ShoppingCart addProduct(int userId, int productId)
    {
        if (userId <= 0 || productId <= 0)
        {
            throw new IllegalArgumentException(
                    "User ID and product ID must be positive");
        }

        // TODO:
        // 1. Find the product using ProductService.
        // 2. Check whether it is already in the cart.
        // 3. Increase quantity or create a new cart item.
        // 4. Save the changes.

        throw new UnsupportedOperationException(
                "Adding products has not been implemented yet");
    }

    // PUT: Update quantity
    @Transactional
    public void updateProduct(int userId, int productId, int quantity)
    {
        if (userId <= 0 || productId <= 0)
        {
            throw new IllegalArgumentException(
                    "User ID and product ID must be positive");
        }

        if (quantity < 0)
        {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative");
        }

        // TODO:
        // 1. Find the existing cart item.
        // 2. Update its quantity.
        // 3. If quantity is zero, remove the item.
        // 4. Save the changes.

        throw new UnsupportedOperationException(
                "Updating cart quantity has not been implemented yet");
    }

    // DELETE: Clear shopping cart
    @Transactional
    public void clearCart(int userId)
    {
        if (userId <= 0)
        {
            throw new IllegalArgumentException("Invalid user ID");
        }

        // TODO: Delete all cart items belonging to this user.

        throw new UnsupportedOperationException(
                "Clearing the cart has not been implemented yet");
    }

    // Reuse the existing retrieval method
    public ShoppingCart getCart(int userId)
    {
        return getByUserId(userId);
    }
}