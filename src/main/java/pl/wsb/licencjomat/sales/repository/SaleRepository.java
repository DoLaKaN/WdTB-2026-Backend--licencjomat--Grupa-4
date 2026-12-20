package pl.wsb.licencjomat.sales.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.licencjomat.sales.entity.Sale;

import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    @EntityGraph(attributePaths = {"customer", "product"})
    List<Sale> findAllByOrderByIdAsc();

    List<Sale> findByCustomer_TaxNumber(String taxNumber);
    List<Sale> findByCustomer_TaxNumberOrderByPurchasedOnDesc(String taxNumber);
}
