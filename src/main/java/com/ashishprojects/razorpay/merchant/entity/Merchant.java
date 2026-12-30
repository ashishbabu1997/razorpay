package com.ashishprojects.razorpay.merchant.entity;

import com.ashishprojects.razorpay.commons.enums.BusinessType;
import com.ashishprojects.razorpay.commons.enums.MerchantStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "merchant")
public class Merchant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false,length = 200)
    private String name;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(length = 200)
    private String contactNumber;


    @Column(length = 50)
    @Enumerated(EnumType.STRING)
    private BusinessType businessType;

    @Column(length=50)
    private String businessName;

    @Column(length=300)
    private String websiteUrl;

    @Column(nullable = false)
    private MerchantStatus merchantStatus=MerchantStatus.PENDING_KYC;

    @Column(length=20)
    private String gstNumber;

    @Column(length = 20)
    private String panNumber;

    @Column(length = 200)
    private String settlementBankAccountNumber;

    @Column(length = 20)
    private String settlementBankIfsc;

    @Column(length = 200)
    private String settlementBankAccountHolderName;
}
