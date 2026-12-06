package pl.wsb.licencjomat.product.repository;

import java.math.BigDecimal;

public interface ProductSalesSummary {

    String getProductName();

    long getSalesCount();

    BigDecimal getRevenue();
}
