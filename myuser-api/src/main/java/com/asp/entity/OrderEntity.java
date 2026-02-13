package com.asp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Data
@Table(name = "ORDERS")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long orderId;

    @Column(name = "order_tracking_num", length = 255)
    private String orderTrackingNum;

    @Column(name = "total_price", precision = 19, scale = 2)
    private Integer totalQuantity;

      @Column(name = "order_status", length = 50)
    private String orderStatus;

    @Column(name = "delivery_date")
    private LocalDateTime deliveryDate;

    @Column(name = "payment_status", length = 50)
    private String paymentStatus;

    @Column(name = "razorpay_payment_id", length = 255)
    private String razorpayOrderId;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userId")
    private UserEntity user;

      @ManyToOne
    @JoinColumn(name = "shipping_addr_id", referencedColumnName = "addr_id")
    private ShippingAddressEntity shippingAddress;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;
}

