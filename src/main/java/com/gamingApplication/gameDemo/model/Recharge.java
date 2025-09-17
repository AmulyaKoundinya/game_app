package com.gamingApplication.gameDemo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "recharges")
public class Recharge {
    @Id
    private String id;
    private String memberId;
    private double amount;   // constraint: >=100 and <=2000

    // getters & setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public double getAmount() { return amount; }
    public void setAmount(float amount) { this.amount = amount; }
}
