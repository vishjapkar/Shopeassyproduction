package com.shopeasy.shopeasy.cart;

import com.shopeasy.shopeasy.cart.dto.CartItemRequestDTO;
import com.shopeasy.shopeasy.cart.dto.CartItemResponseDTO;

public interface CartService {

    CartItemResponseDTO addToCart(Long userId, CartItemRequestDTO request);

    CartItemResponseDTO getCart(Long userId);

    CartItemResponseDTO updateQuantity(Long userId, Long productId, Integer quantity);

    CartItemResponseDTO removeFromCart(Long userId,Long productId);

    void clearCart(Long userId);

}
