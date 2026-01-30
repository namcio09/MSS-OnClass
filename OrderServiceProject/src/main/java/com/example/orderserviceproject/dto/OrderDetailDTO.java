package com.example.orderserviceproject.dto;

public class OrderDetailDTO {

    private Long orchidId;
    private int quantity;

    public OrderDetailDTO() {
    }

    public OrderDetailDTO(Long orchidId, int quantity) {
        this.orchidId = orchidId;
        this.quantity = quantity;
    }

    public Long getOrchidId() {
        return orchidId;
    }

    public void setOrchidId(Long orchidId) {
        this.orchidId = orchidId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
