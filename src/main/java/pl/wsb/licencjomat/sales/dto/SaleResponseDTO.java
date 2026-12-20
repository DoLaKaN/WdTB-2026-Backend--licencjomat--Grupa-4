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

    private SaleResponseDTO(Sale sale) {
        this.id = sale.getId();
        this.customerName = sale.getCustomer().getCompanyName();
        this.productName = sale.getProduct().getName();
        this.purchasedOn = sale.getPurchasedOn();
        this.expiresOn = sale.getExpiresOn();
        this.totalPrice = sale.getTotalPrice();
        this.status = sale.getStatus();
    }

    public static SaleResponseDTO from(Sale sale) {
        return new SaleResponseDTO(sale);
    }

    public Long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProductName() {
        return productName;
    }

    public LocalDate getPurchasedOn() {
        return purchasedOn;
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
