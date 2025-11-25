package org.springframework.samples.petclinic.order;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.samples.petclinic.owner.Owner;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Table("order_")
public class Order {

    @Id
    @Column("id")
    private Long id;

    @Column("number")
    private String number;

    @Column("order_statuses")
    private OrderStatus orderStatuses = OrderStatus.NEW;

    @Column("owner_id")
    private AggregateReference<Owner, Integer> owner;

    @Column("owner_pet_id")
    private Integer owner_pet_id;

    @Column("owner_visit_id")
    private Integer owner_visit_id;

    @MappedCollection(idColumn = "order__id", keyColumn = "order__key")
    private List<OrderItem> orderItems = new ArrayList<>();

    @MappedCollection(idColumn = "order__id")
    private Set<OrderPaymentRef> orderPaymentRefs = new LinkedHashSet<>();

    @Column("total_cost")
    private BigDecimal totalCost;

    @CreatedDate
    private Instant createdDate;

    @LastModifiedDate
    private Instant lastModifiedDate;

    public OrderStatus getOrderStatuses() {
        return orderStatuses;
    }

    public void setOrderStatuses(OrderStatus orderStatuses) {
        this.orderStatuses = orderStatuses;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public Set<OrderPaymentRef> getOrderPaymentRefs() {
        return orderPaymentRefs;
    }

    public void setOrderPaymentRefs(Set<OrderPaymentRef> orderPaymentRefs) {
        this.orderPaymentRefs = orderPaymentRefs;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public Integer getOwner_visit_id() {
        return owner_visit_id;
    }

    public void setOwner_visit_id(Integer owner_visit_id) {
        this.owner_visit_id = owner_visit_id;
    }

    public Integer getOwner_pet_id() {
        return owner_pet_id;
    }

    public void setOwner_pet_id(Integer owner_pet_id) {
        this.owner_pet_id = owner_pet_id;
    }

    public AggregateReference<Owner, Integer> getOwner() {
        return owner;
    }

    public void setOwner(AggregateReference<Owner, Integer> owner) {
        this.owner = owner;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
