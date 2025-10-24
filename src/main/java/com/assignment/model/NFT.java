package com.assignment.model;

import lombok.Data;

import java.sql.Timestamp;
@Data
public class NFT {
    private int id;
    private String name;
    private String description;
    private String imageUrl;
    private double price;
    private Timestamp createdAt;
    private String creator;
    private String categoryCode;
    private String walletAddress;
    private String status; // đang bán, đã bán, không bán

    // ===== Constructors =====
    public NFT() {}

    public NFT(String name, String description, String imageUrl, double price,
               Timestamp createdAt, String creator, String categoryCode,
               String walletAddress, String status) {
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.price = price;
        this.createdAt = createdAt;
        this.creator = creator;
        this.categoryCode = categoryCode;
        this.walletAddress = walletAddress;
        this.status = status;
    }
}

