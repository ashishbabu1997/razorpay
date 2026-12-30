package com.ashishprojects.razorpay.commons.entity;

import jakarta.persistence.Embeddable;

import java.math.BigDecimal;

@Embeddable
public class Money {

    private BigDecimal amount;
    private String currency;

    public Money(BigDecimal amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public Money of(BigDecimal amount, String currency) {
        return new Money(amount, currency);
    }

    public Money inr(BigDecimal amount) {
        return new Money(this.amount, "INR");
    }

    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Cannot add Money with different currencies");
        }
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public Money subtract(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Cannot subtract Money with different currencies");
        }
        return new Money(this.amount.subtract(other.amount), this.currency);
    }

}
