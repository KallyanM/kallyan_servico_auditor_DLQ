package com.kallyan.servico_auditor_dlq.domain.model;

import java.util.List;

public class OrderEvent {

    private String zipCode;
    private Long customerId;
    private List<OrderItem> orderItems;
    private String origin;
    private String occurredAt;

    public OrderEvent() {}

    public OrderEvent(String zipCode, Long customerId, List<OrderItem> orderItems,
                      String origin, String occurredAt) {
        this.zipCode = zipCode;
        this.customerId = customerId;
        this.orderItems = orderItems;
        this.origin = origin;
        this.occurredAt = occurredAt;
    }

    public int totalItems() {
        if (orderItems == null) return 0;
        return orderItems.stream()
                .mapToInt(OrderItem::getAmount)
                .sum();
    }

    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public List<OrderItem> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItem> orderItems) { this.orderItems = orderItems; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getOccurredAt() { return occurredAt; }
    public void setOccurredAt(String occurredAt) { this.occurredAt = occurredAt; }

    public static class OrderItem {
        private Integer sku;
        private Integer amount;

        public OrderItem() {}

        public OrderItem(Integer sku, Integer amount) {
            this.sku = sku;
            this.amount = amount;
        }

        public Integer getSku() { return sku; }
        public void setSku(Integer sku) { this.sku = sku; }

        public Integer getAmount() { return amount; }
        public void setAmount(Integer amount) { this.amount = amount; }
    }
}
