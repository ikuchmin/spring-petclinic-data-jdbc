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

    @Column("owner_id")
    private AggregateReference<Owner, Integer> owner;

    @Column("owner_pet_id")
    private Integer ownerPetId;

    @Column("owner_visit_id")
    private Long ownerVisitId;

    @MappedCollection(idColumn = "order__id", keyColumn = "order__key")
    private List<OrderItem> orderItems = new ArrayList<>();

    @MappedCollection(idColumn = "order__id")
    private Set<OrderPaymentRef> orderPaymentRefs = new LinkedHashSet<>();

    @Column("order_status")
    private OrderStatus orderStatus = OrderStatus.NEW;

    @Column("total_amount")
    private BigDecimal totalAmount;

    @CreatedDate
    private Instant createdDate;

    @LastModifiedDate
    private Instant lastModifiedDate;

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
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

    public Long getOwnerVisitId() {
        return ownerVisitId;
    }

    public void setOwnerVisitId(Long ownerVisitId) {
        this.ownerVisitId = ownerVisitId;
    }

    public Integer getOwnerPetId() {
        return ownerPetId;
    }

    public void setOwnerPetId(Integer ownerPetId) {
        this.ownerPetId = ownerPetId;
    }

    public AggregateReference<Owner, Integer> getOwner() {
        return owner;
    }

    public void setOwner(AggregateReference<Owner, Integer> owner) {
        this.owner = owner;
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
