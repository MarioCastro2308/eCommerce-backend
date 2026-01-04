package com.caem.ecommerce.service;

import com.caem.ecommerce.dto.Purchase;
import com.caem.ecommerce.dto.PurchaseResponse;

public interface CheckoutService {
	public PurchaseResponse placeOrder(Purchase purchase);
}
