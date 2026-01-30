package com.example.orderserviceproject.dto;

import java.util.List;

public class OrderDTO {

    private Long accountId;
    private List<OrderDetailDTO> details;
    private String orderStatus;

    public OrderDTO() {
    }

    public OrderDTO(Long accountId, List<OrderDetailDTO> details, String orderStatus) {
        this.accountId = accountId;
        this.details = details;
        this.orderStatus = orderStatus;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public List<OrderDetailDTO> getDetails() {
        return details;
    }

    public void setDetails(List<OrderDetailDTO> details) {
        this.details = details;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }
}
