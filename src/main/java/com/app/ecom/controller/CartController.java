package com.app.ecom.controller;

import com.app.ecom.dto.cartItemRequest;
import com.app.ecom.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/cart")
@RequiredArgsConstructor
public class CartController {

    private  final CartService cartService;

    @PostMapping
    public ResponseEntity<String> addItem(@RequestHeader("X-User-ID") String  userId, @RequestBody cartItemRequest request){
            if(!cartService.addCart(userId,request)){
            return ResponseEntity.badRequest().body("product is out of stock");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @DeleteMapping("/item/{productId}")
    public ResponseEntity<Void> removeFormCart(
            @RequestHeader("X-User-ID") String userId,
            @PathVariable Long productId) {
        boolean deleted = cartService.deleteItemFromCart(userId, productId);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();


    }

}
