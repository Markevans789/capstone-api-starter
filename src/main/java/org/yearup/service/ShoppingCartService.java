package org.yearup.service;

import org.springframework.stereotype.Service;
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

    public ShoppingCart getByUserId(int userId)
    {
        // TODO: Retrieve the user's shopping cart
        return null;
    }

    // POST: Add a product
    public ShoppingCart addProduct(int userId, int productId)
    {
        // TODO: Add product or increase quantity
        return null;
    }

    // PUT: Update quantity
    public void updateProduct(int userId, int productId, int quantity)
    {
        // TODO: Update existing product quantity
    }

    // DELETE: Clear shopping cart
    public void clearCart(int userId)
    {
        // TODO: Delete all cart items for this user
    }

    public ShoppingCart getCart(int userId) {
        return null;
    }
}