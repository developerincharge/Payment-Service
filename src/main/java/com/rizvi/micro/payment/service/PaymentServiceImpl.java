package com.rizvi.micro.payment.service;

import com.rizvi.micro.payment.entity.TransactionDetails;
import com.rizvi.micro.payment.model.PaymentMode;
import com.rizvi.micro.payment.model.PaymentRequest;
import com.rizvi.micro.payment.model.PaymentResponse;
import com.rizvi.micro.payment.repository.TransactionDetailsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;


@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    private TransactionDetailsRepository transactionDetailsRepository;

    @Override
    public Long doPayment(PaymentRequest paymentRequest) {
     log.info("Recording Payment Details : {} ", paymentRequest);

        TransactionDetails transactionDetails = TransactionDetails.builder()
                .orderId(paymentRequest.getOrderId())
                .paymentMode(paymentRequest.getPaymentMode().name())
                .referenceNumber(paymentRequest.getReferenceNumber())
                .paymentDate(Instant.now())
                .paymentStatus("SUCCESS")
                .amount(paymentRequest.getAmount())
                .build();
           log.info("Transaction Details : {} ", transactionDetails.getAmount(), transactionDetails.getOrderId());
         transactionDetailsRepository.save(transactionDetails);
        log.info("Transaction Completed with Id : {} ", transactionDetails.getId());
        return transactionDetails.getId();
    }

    @Override
    public PaymentResponse getPaymentDetailsByOrderId(long orderId) {
        log.info("Getting Payment Details for Order Id : {} ", orderId);
        TransactionDetails transactionDetails = transactionDetailsRepository.findByOrderId(orderId);
        if (transactionDetails != null) {
            PaymentResponse paymentResponse = PaymentResponse.builder()
                    .paymentId(transactionDetails.getId())
                    .paymentDate(transactionDetails.getPaymentDate())
                    .paymentMode(PaymentMode.valueOf(transactionDetails.getPaymentMode()))
                    .status(transactionDetails.getPaymentStatus())
                    .amount(transactionDetails.getAmount())
                    .orderId(transactionDetails.getOrderId())
                    .build();
            return paymentResponse;
        }
        return null;
    }
}
