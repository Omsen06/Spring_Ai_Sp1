package org.example.sp1.Postgres;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "desc_orders")
public class Order_Entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "order_id", unique = true)
    private String orderId;

    private String customer_name;
    private String product_name;
    private String order_status;
    private LocalDate expected_delivery;

    public Order_Entity() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getOrder_status() {
        return order_status;
    }

    public void setOrder_status(String order_status) {
        this.order_status = order_status;
    }

    public LocalDate getExpected_delivery() {
        return expected_delivery;
    }

    public void setExpected_delivery(LocalDate expected_delivery) {
        this.expected_delivery = expected_delivery;
    }
}