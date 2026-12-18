package pl.wsb.licencjomat.sales.dto;

import pl.wsb.licencjomat.sales.entity.Sale;
import pl.wsb.licencjomat.sales.entity.SaleStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class SaleResponseDTO {

    private final Long id;
    private final String customerName;
    private final String productName;
    private final LocalDate purchasedOn;
    private final LocalDate expiresOn;
    private final BigDecimal totalPrice;
    private final SaleStatus status;

    public SaleResponseDTO(Long id, String customerName, String productName, LocalDate purchasedOn,
                           LocalDate expiresOn, BigDecimal totalPrice, SaleStatus status) {
        this.id = id;
        this.customerName = customerName;
        this.productName = productName;
        this.purchasedOn = purchasedOn;
        this.expiresOn = expiresOn;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public static SaleResponseDTO from(Sale s) {
        return new SaleResponseDTO(s.getId(), s.getCustomer().getCompanyName(), s.getProduct().getName(),
                s.getPurchasedOn(), s.getExpiresOn(), s.getTotalPrice(), s.getStatus());
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getProductName() { return productName; }
    public LocalDate getPurchasedOn() { return purchasedOn; }
    public LocalDate getExpiresOn() { return expiresOn; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public SaleStatus getStatus() { return status; }
}