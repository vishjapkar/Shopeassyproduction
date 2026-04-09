package com.shopeasy.shopeasy.cart.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemResponseDTO {
    private Long cartItemId;
    private Long productId;
    private String productName;
    private BigDecimal productPrice;
    private Integer quantity;
    private BigDecimal subtotal; //price*quantity
    private Long userId;
    private List<CartItemResponseDTO> items;
    private Integer totalItems;
    private BigDecimal totalPrice;
}
