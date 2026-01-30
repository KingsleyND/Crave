package com.crave.CraveApp.order.repository;

import com.crave.CraveApp.auth_users.entity.User;
import com.crave.CraveApp.enums.OrderStatus;
import com.crave.CraveApp.order.entity.Order;
import lombok.Data;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findByOrderStatus(OrderStatus orderStatus, Pageable pageable);

    List<Order> findByUserOrderByOrderDateDesc(User user);  //Order by date descending

    @Query("SELECT COUNT(DISTINCT o.user.id) FROM Order o") //order.user.id
    long countDistinctUsers();
}
