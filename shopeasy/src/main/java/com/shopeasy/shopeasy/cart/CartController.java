package com.shopeasy.shopeasy.cart;

import com.shopeasy.shopeasy.cart.dto.CartItemRequestDTO;
import com.shopeasy.shopeasy.cart.dto.CartItemResponseDTO;
import com.shopeasy.shopeasy.cart.dto.CartItemResponseDTO;
import com.shopeasy.shopeasy.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    // ─── ADD TO CART ──────────────────────────────────────
    @PostMapping("/{userId}")
    public ResponseEntity<ApiResponse<CartItemResponseDTO>> addToCart(
            @PathVariable Long userId,
            @Valid @RequestBody CartItemRequestDTO request) {

        CartItemResponseDTO data = cartService.addToCart(userId, request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Item added to cart successfully", data));
    }

    // ─── GET CART ─────────────────────────────────────────
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<CartItemResponseDTO>> getCart(
            @PathVariable Long userId) {

        CartItemResponseDTO data = cartService.getCart(userId);
        return ResponseEntity
                .ok(ApiResponse.success("Cart fetched successfully", data));
    }

    // ─── UPDATE QUANTITY ──────────────────────────────────
    @PutMapping("/{userId}/product/{productId}")
    public ResponseEntity<ApiResponse<CartItemResponseDTO>> updateQuantity(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestParam Integer quantity) {

        CartItemResponseDTO data = cartService.updateQuantity(userId, productId, quantity);
        return ResponseEntity
                .ok(ApiResponse.success("Cart updated successfully", data));
    }

    // ─── REMOVE ITEM ──────────────────────────────────────
    @DeleteMapping("/{userId}/product/{productId}")
    public ResponseEntity<ApiResponse<CartItemResponseDTO>> removeFromCart(
            @PathVariable Long userId,
            @PathVariable Long productId) {

        CartItemResponseDTO data = cartService.removeFromCart(userId, productId);
        return ResponseEntity
                .ok(ApiResponse.success("Item removed from cart successfully", data));
    }

    // ─── CLEAR CART ───────────────────────────────────────
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> clearCart(
            @PathVariable Long userId) {

        cartService.clearCart(userId);
        return ResponseEntity
                .ok(ApiResponse.success("Cart cleared successfully", null));
    }
}

