package com.ashishprojects.razorpay.merchant.entity;

import com.ashishprojects.razorpay.commons.enums.Environment;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name="api_key")
public class ApiKey {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "merchant_id",nullable = false)
    private Merchant merchant;

    @Column(length = 200,nullable = false,unique = true)
    private String apiKey;

    @Column(length = 200,nullable = false)
    private String secretKeyHash;

    @Enumerated(EnumType.STRING)
    private Environment environment;

    @Column(nullable = false)
    private boolean enabled=true;

    private java.time.LocalDateTime lastUsedAt;
    private java.time.LocalDateTime rotatedAt;
    private java.time.LocalDateTime gracePeriodExipresAt;
}
