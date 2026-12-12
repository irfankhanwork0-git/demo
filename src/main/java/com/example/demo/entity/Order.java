/*
 * package com.example.demo.entity;
 * 
 * import jakarta.persistence.*;
 * 
 * @Entity
 * 
 * @Table(name = "orders") public class Order {
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
 * 
 * @Column(name = "user_id") private Long userId;
 * 
 * @Column(name = "product_id") private Long productId;
 * 
 * private Integer quantity;
 * 
 * @Column(name = "total_price") private Double totalPrice;
 * 
 * private String status;
 * 
 * @ManyToOne(fetch = FetchType.EAGER)
 * 
 * @JoinColumn( name = "product_id", referencedColumnName = "id", insertable =
 * false, updatable = false ) private Product product;
 * 
 * public Long getId() { return id; }
 * 
 * public Long getUserId() { return userId; }
 * 
 * public void setUserId(Long userId) { this.userId = userId; }
 * 
 * public Long getProductId() { return productId; }
 * 
 * public void setProductId(Long productId) { this.productId = productId; }
 * 
 * public Integer getQuantity() { return quantity; }
 * 
 * public void setQuantity(Integer quantity) { this.quantity = quantity; }
 * 
 * public Double getTotalPrice() { return totalPrice; }
 * 
 * public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice;
 * }
 * 
 * public String getStatus() { return status; }
 * 
 * public void setStatus(String status) { this.status = status; }
 * 
 * public Product getProduct() { return product; } }
 */

package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "product_id")
    private Long productId;

    private Integer quantity;

    @Column(name = "total_price")
    private Double totalPrice;

    private String status;

    // Delivery address
    private String fullName;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String pincode;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
        name = "product_id",
        referencedColumnName = "id",
        insertable = false,
        updatable = false
    )
    private Product product;

    public Long getId() { return id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public Product getProduct() { return product; }
}