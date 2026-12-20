package pl.wsb.licencjomat.sales.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.licencjomat.customer.entity.Customer;
import pl.wsb.licencjomat.customer.repository.CustomerRepository;
import pl.wsb.licencjomat.product.entity.Product;
import pl.wsb.licencjomat.product.repository.ProductRepository;
import pl.wsb.licencjomat.sales.dto.NewSaleRequestDTO;
import pl.wsb.licencjomat.sales.dto.SaleResponseDTO;
import pl.wsb.licencjomat.sales.entity.Sale;
import pl.wsb.licencjomat.sales.repository.SaleRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class SaleService {

    private final SaleRepository sales;
    private final CustomerRepository customers;
    private final ProductRepository products;

    public SaleService(SaleRepository sales, CustomerRepository customers, ProductRepository products) {
        this.sales = sales;
        this.customers = customers;
        this.products = products;
    }

    public List<SaleResponseDTO> all() {
        return sales.findAllByOrderByIdAsc().stream()
                .map(SaleResponseDTO::from)
                .toList();
    }

    @Transactional
    public SaleResponseDTO create(NewSaleRequestDTO request) {
        Customer customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));
        Product product = products.findById(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundException(request.getProductId()));

        LocalDate purchasedOn = LocalDate.now();
        LocalDate expiresOn = purchasedOn.plusDays(product.getValidityDays());
        Sale sale = new Sale(customer, product, purchasedOn, UUID.randomUUID().toString(),
                expiresOn, product.getPrice());
        return SaleResponseDTO.from(sales.save(sale));
    }
}
