package com.legion.cashback.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "COUPON")
public class Coupon {
    @Id
    @Column(name="code", length=100)
    private String code;

    @Column(name="percentage")
    private int percentage;

    public Coupon() {}
    public Coupon(String code, int percentage) {
        this.code = code;
        this.percentage = percentage;
    }

    // getters/setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public int getPercentage() { return percentage; }
    public void setPercentage(int percentage) { this.percentage = percentage; }
}
