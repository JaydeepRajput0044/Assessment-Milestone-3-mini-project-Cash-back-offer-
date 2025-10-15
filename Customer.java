package com.legion.cashback.model;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "CUSTOMER")
public class Customer {
    @Id
    @Column(name="cust_id", length=50)
    private String custId;

    @Column(name="password", nullable=false)
    private String password;

    @Column(name="balance", nullable=false)
    private BigDecimal balance;

    public Customer() {}

    public Customer(String custId, String password, BigDecimal balance) {
        this.custId = custId;
        this.password = password;
        this.balance = balance;
    }

    // getters and setters
    public String getCustId() { return custId; }
    public void setCustId(String custId) { this.custId = custId; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}
