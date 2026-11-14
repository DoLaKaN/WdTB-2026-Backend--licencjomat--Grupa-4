package pl.wsb.licencjomat.sales.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import pl.wsb.licencjomat.customer.entity.Customer;
import pl.wsb.licencjomat.product.entity.Product;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/** Zakup licencji łączy klienta z produktem i przechowuje dane konkretnej transakcji. */
@Entity
@Table(name = "sale")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "purchased_on", nullable = false)
    private LocalDate purchasedOn;

    @Column(name = "license_key", nullable = false, unique = true, length = 80)
    private String licenseKey;

    @Column(name = "expires_on", nullable = false)
    private LocalDate expiresOn;

    @Column(name = "total_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private SaleStatus status;

    protected Sale() {
    }

    public Sale(Customer customer, Product product, LocalDate purchasedOn, String licenseKey,
                LocalDate expiresOn, BigDecimal totalPrice) {
        this(customer, product, purchasedOn, licenseKey, expiresOn, totalPrice, SaleStatus.PENDING);
    }

    public Sale(Customer customer, Product product, LocalDate purchasedOn, String licenseKey,
                LocalDate expiresOn, BigDecimal totalPrice, SaleStatus status) {
        this.customer = Objects.requireNonNull(customer);
        this.product = Objects.requireNonNull(product);
        this.purchasedOn = purchasedOn;
        this.licenseKey = licenseKey;
        this.expiresOn = expiresOn;
        this.totalPrice = totalPrice;
        this.status = status;
        customer.addSale(this);
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public LocalDate getPurchasedOn() {
        return purchasedOn;
    }

    public String getLicenseKey() {
        return licenseKey;
    }

    public LocalDate getExpiresOn() {
        return expiresOn;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public SaleStatus getStatus() {
        return status;
    }
}
