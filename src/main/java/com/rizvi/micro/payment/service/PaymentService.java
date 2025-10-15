package com.rizvi.micro.payment.service;

import com.rizvi.micro.payment.model.PaymentRequest;
import com.rizvi.micro.payment.model.PaymentResponse;

public interface PaymentService {
    Long doPayment(PaymentRequest paymentRequest);

    PaymentResponse getPaymentDetailsByOrderId(long orderId);

}
