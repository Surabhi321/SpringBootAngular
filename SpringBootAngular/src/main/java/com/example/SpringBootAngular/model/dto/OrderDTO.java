package com.example.SpringBootAngular.model.dto;

import jakarta.persistence.Id;

public class OrderDTO {
    private Integer productId;
    private String productName;
    private Integer Totalprice;
    private Integer quantity;

    public OrderDTO() {
    }

    @Override
    public String toString() {
        return "OrderDTO{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", Totalprice=" + Totalprice +
                ", quantity=" + quantity +
                '}';
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getTotalprice() {
        return Totalprice;
    }

    public void setTotalprice(Integer totalprice) {
        Totalprice = totalprice;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
