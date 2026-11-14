package pl.wsb.licencjomat.product.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 120)
    private String name;

    @Column(name = "available_quantity", nullable = false)
    private Integer availableQuantity;

    @Column(name = "validity_days", nullable = false)
    private Integer validityDays;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    protected Product() {
    }

    public Product(String name, Integer availableQuantity, Integer validityDays, BigDecimal price) {
        this.name = name;
        this.availableQuantity = availableQuantity;
        this.validityDays = validityDays;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getAvailableQuantity() {
        return availableQuantity;
    }

    public Integer getValidityDays() {
        return validityDays;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
