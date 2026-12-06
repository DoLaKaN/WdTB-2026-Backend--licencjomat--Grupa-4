package pl.wsb.licencjomat.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.licencjomat.product.entity.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
            select p.name as productName,
                   count(s) as salesCount,
                   sum(s.totalPrice) as revenue
            from Sale s
            join s.product p
            group by p.name
            order by p.name
            """)
    List<ProductSalesSummary> salesSummary();
}
