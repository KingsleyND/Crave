package com.crave.CraveApp.cart.repository;

import com.crave.CraveApp.cart.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByUser_Id(Long userId);  // "findByUser_Id" is JPA naming convention
}
