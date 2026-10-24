package pl.wsb.licencjomat.sales.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "sale")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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

    public Sale(LocalDate purchasedOn, String licenseKey, LocalDate expiresOn, BigDecimal totalPrice) {
        this(purchasedOn, licenseKey, expiresOn, totalPrice, SaleStatus.PENDING);
    }

    public Sale(LocalDate purchasedOn, String licenseKey, LocalDate expiresOn, BigDecimal totalPrice,
                SaleStatus status) {
        this.purchasedOn = purchasedOn;
        this.licenseKey = licenseKey;
        this.expiresOn = expiresOn;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Long getId() {
        return id;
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
