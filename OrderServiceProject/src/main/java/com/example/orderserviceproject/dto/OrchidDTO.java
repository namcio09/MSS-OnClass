package com.example.orderserviceproject.dto;

public class OrchidDTO {

    private Long orchidId;
    private String orchidName;
    private double price;

    public OrchidDTO() {
    }

    public OrchidDTO(Long orchidId, String orchidName, double price) {
        this.orchidId = orchidId;
        this.orchidName = orchidName;
        this.price = price;
    }

    public Long getOrchidId() {
        return orchidId;
    }

    public void setOrchidId(Long orchidId) {
        this.orchidId = orchidId;
    }

    public String getOrchidName() {
        return orchidName;
    }

    public void setOrchidName(String orchidName) {
        this.orchidName = orchidName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
