package com.caem.ecommerce.dto;

import java.util.Set;

import com.caem.ecommerce.entity.Address;
import com.caem.ecommerce.entity.Customer;
import com.caem.ecommerce.entity.Order;
import com.caem.ecommerce.entity.OrderItem;

import lombok.Data;

@Data
public class Purchase {
	private Customer customer;
	private Address shippingAddress;
	private Address billingAddress;
	private Order order;
	private Set<OrderItem> orderItems;
}
