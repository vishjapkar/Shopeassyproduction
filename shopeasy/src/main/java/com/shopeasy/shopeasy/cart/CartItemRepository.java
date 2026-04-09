package com.shopeasy.shopeasy.cart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface CartItemRepository extends JpaRepository<CartItem,Long> {

    List<CartItem>findByUserId(Long userId);

    //find the specific item in user's cart
    Optional<CartItem> findByUserIdAndProductId(Long userId,Long product);

    //clear entire cart after order placed
    void deleteByUserId(Long userId);


}
