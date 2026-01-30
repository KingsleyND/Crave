package com.crave.CraveApp.order.dtos;


import com.crave.CraveApp.menu.dtos.MenuDTO;
import com.crave.CraveApp.menu.entity.Menu;
import com.crave.CraveApp.order.entity.Order;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderItemDTO {

    private Long id;

    private Long menu_id;


    private MenuDTO menu; //food item name basically

    private int quantity;

    private BigDecimal pricePerUnit;

    private BigDecimal subtotal;

}
