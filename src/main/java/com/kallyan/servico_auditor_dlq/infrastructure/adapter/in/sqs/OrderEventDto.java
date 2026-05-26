package com.kallyan.servico_auditor_dlq.infrastructure.adapter.in.sqs;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class OrderEventDto {

    @JsonProperty("zipCode")
    private String zipCode;

    @JsonProperty("customerId")
    private Long customerId;

    @JsonProperty("orderItems")
    private List<OrderItemDto> orderItems;

    @JsonProperty("origin")
    private String origin;

    @JsonProperty("occurredAt")
    private String occurredAt;

    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public List<OrderItemDto> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItemDto> orderItems) { this.orderItems = orderItems; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getOccurredAt() { return occurredAt; }
    public void setOccurredAt(String occurredAt) { this.occurredAt = occurredAt; }

    public static class OrderItemDto {
        @JsonProperty("sku")
        private Integer sku;

        @JsonProperty("amount")
        private Integer amount;

        public Integer getSku() { return sku; }
        public void setSku(Integer sku) { this.sku = sku; }

        public Integer getAmount() { return amount; }
        public void setAmount(Integer amount) { this.amount = amount; }
    }
}
