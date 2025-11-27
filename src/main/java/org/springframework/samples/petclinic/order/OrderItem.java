package org.springframework.samples.petclinic.order;

import org.springframework.data.annotation.Id;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.samples.petclinic.product.Product;

@Table("order_item")
public class OrderItem {

    @Id
    @Column("id")
    private Long id;

    @Column("product_id")
    private AggregateReference<Product, Long> product;

    @Column("quantity")
    private Integer quantity;

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public AggregateReference<Product, Long> getProduct() {
        return product;
    }

    public void setProduct(AggregateReference<Product, Long> product) {
        this.product = product;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
