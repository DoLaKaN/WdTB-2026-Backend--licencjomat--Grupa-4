package pl.wsb.licencjomat.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.licencjomat.customer.entity.Customer;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("""
            select distinct c
            from Sale s
            join s.customer c
            join s.product p
            where p.name = :productName
            """)
    List<Customer> customersWhoBought(@Param("productName") String productName);
}
