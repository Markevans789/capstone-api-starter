package org.yearup.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yearup.models.ShoppingCart;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController
{
    private ShoppingCartService shoppingCartService;
    private UserService userService;



    public ShoppingCartController(
            ShoppingCartService shoppingCartService,
            UserService userService)
    {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }


    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();
        return shoppingCartService.getCart(userId);
    }

    @PutMapping("/products/{productId}")
    public ShoppingCart updateProduct(
            @PathVariable int productId,
            @RequestBody ShoppingCartItem item,
            Principal principal)
    {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        shoppingCartService.updateProduct(
                userId,
                productId,
                item.getQuantity()
        );

        return shoppingCartService.getCart(userId);
    }
    // http://localhost:8080/cart/products/15  (15 is the productId to be added)
    // return the updated cart with status 201 Created


    // add a PUT method to update an existing product in the cart - the url should be
    // http://localhost:8080/cart/products/15  (15 is the productId to be updated)
    // the BODY should be a ShoppingCartItem - quantity is the only value that will be updated; return the cart (200 OK)


    @DeleteMapping
    public ShoppingCart clearCart(Principal principal)
    {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        shoppingCartService.clearCart(userId);

        return shoppingCartService.getCart(userId);
    }
    // http://localhost:8080/cart  - return the (now empty) cart so the front end can refresh it (200 OK)

}
