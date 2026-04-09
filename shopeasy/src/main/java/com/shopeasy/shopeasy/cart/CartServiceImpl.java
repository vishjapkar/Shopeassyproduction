package com.shopeasy.shopeasy.cart;

import com.shopeasy.shopeasy.Product.Product;
import com.shopeasy.shopeasy.Product.ProductRepository;
import com.shopeasy.shopeasy.cart.dto.CartItemRequestDTO;
import com.shopeasy.shopeasy.cart.dto.CartItemResponseDTO;
import com.shopeasy.shopeasy.common.Exception.ResourceNotFoundException;
import com.shopeasy.shopeasy.user.User;
import com.shopeasy.shopeasy.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService{

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;


    @Override
    @Transactional
    public CartItemResponseDTO addToCart(Long userId, CartItemRequestDTO request) {
        //Validate user exists
        User user=userRepository.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("User not found:"+userId));
        //Validate Product exists
        Product product=productRepository.findById(request.getProductId())
                .orElseThrow(()->new ResourceNotFoundException("Product not found: "+request.getProductId()));

        //validate stock
        if (product.getStock()< request.getQuantity()){
            throw new ResourceNotFoundException(
                    "only "+product.getStock()+"items available in stock");
        }

        //4 If product already in cart update quantity
        // if not add as new cart item

        Optional<CartItem> existingItem=cartItemRepository
                .findByUserIdAndProductId(userId,request.getProductId());

        if (existingItem.isPresent()){
            CartItem item=existingItem.get();
            item.setQuantity(item.getQuantity()+request.getQuantity());
        }
        else{
             CartItem newItem=CartItem.builder()
                     .user(user)
                     .product(product)
                     .quantity(request.getQuantity())
                     .build();
             cartItemRepository.save(newItem);

        }

return  getCart(userId);


    }




    @Override
    @Transactional(readOnly = true)
    public CartItemResponseDTO getCart(Long userId) {
        if(!userRepository.existsById(userId)){
            throw new ResourceNotFoundException("User not found:"+userId);
        }

        List<CartItem> items=cartItemRepository.findByUserId(userId);

        List<CartItemResponseDTO> itemDTOs=items.stream()
                .map(this::toItemDTO)
                .collect(Collectors.toList());

        BigDecimal totalPrice=itemDTOs.stream()
                .map(CartItemResponseDTO::getSubtotal)
                .reduce(BigDecimal.ZERO,BigDecimal::add);

        Integer totalItems=items.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();

   return  CartItemResponseDTO.builder()
        .userId(userId)
        .items(itemDTOs)
        .totalItems(totalItems)
        .totalPrice(totalPrice)
        .build();


    }

    @Override
    @Transactional
    public CartItemResponseDTO updateQuantity(Long userId, Long productId, Integer quantity) {
        CartItem item = cartItemRepository
                .findByUserIdAndProductId(userId, productId)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found in cart"));

        // Validate stock
        if (item.getProduct().getStock() < quantity) {
            throw new ResourceNotFoundException(
                    "Only " + item.getProduct().getStock() + " items available in stock");
        }

        item.setQuantity(quantity);
        // @Transactional auto-saves

        return getCart(userId);
    }

    @Override
    @Transactional
    public CartItemResponseDTO removeFromCart(Long userId, Long productId) {
        CartItem item=cartItemRepository
                .findByUserIdAndProductId(userId,productId)
                .orElseThrow(()->new ResourceNotFoundException("Item is not found in cart"));
        cartItemRepository.delete(item);

        return getCart(userId);

    }

    @Override
    @Transactional
    public void clearCart(Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found: " + userId);
        }
        cartItemRepository.deleteByUserId(userId);

    }


    // ---- private helper ----

    private CartItemResponseDTO toItemDTO(CartItem item) {
        BigDecimal subtotal = item.getProduct().getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()));

        return CartItemResponseDTO.builder()
                .cartItemId(item.getId())
                .productId(item.getProduct().getId())
                .productName(item.getProduct().getName())
                .productPrice(item.getProduct().getPrice())
                .quantity(item.getQuantity())
                .subtotal(subtotal)
                .build();
    }
}




