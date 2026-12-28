package org.yearup.controllers;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;

import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController {
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;


    public ShoppingCartController(
            ShoppingCartService shoppingCartService,
            UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }


    @GetMapping
    public ShoppingCart getCart(Principal principal) {
        String userName = principal.getName();

        User user = userService.getByUserName(userName);

        int userId = user.getId();

        return shoppingCartService.getCart(userId);
    }

    @PostMapping("/products/{productId}")
    public ResponseEntity<ShoppingCart> addProduct(
            @PathVariable int productId,
            Principal principal) {
        String userName = principal.getName();

        User user = userService.getByUserName(userName);

        int userId = user.getId();

        ShoppingCart cart = shoppingCartService.addProduct(
                userId, productId);

        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }


}
    // http://localhost:8080/cart/products/15 (15 is the productId to be added)
    // return the updated cart with status 201 Created


    // add a PUT method to update an existing product in the cart - the url should be
    // http://localhost:8080/cart/products/15 (15 is the productId to be updated)
    // the BODY should be a ShoppingCartItem - quantity is the only value that will be updated; return the cart (200 OK)

    // http://localhost:8080/cart - return the (now empty) cart so the front end can refresh it (200 OK)
