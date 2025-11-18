package org.springframework.samples.petclinic.order;

import org.springframework.data.annotation.Id;
import org.springframework.data.jdbc.core.mapping.AggregateReference;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.samples.petclinic.product.Product;

import java.math.BigDecimal;

@Table("order_item")
public class OrderItem {

    @Id
    @Column("id")
    private Long id;

    @Column("price")
    private BigDecimal price;

    @Column("count")
    private Integer count;

    @Column("product_name")
    private String productName;

    @Column("cost")
    private BigDecimal cost;

    @Column("product_id")
    private AggregateReference<Product, Long> product;

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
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
