package pl.wsb.licencjomat.customer.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import pl.wsb.licencjomat.account.domain.UserAccount;
import pl.wsb.licencjomat.sales.entity.Sale;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tax_number", nullable = false, unique = true, length = 10)
    private String taxNumber;

    @Column(name = "company_name", nullable = false, length = 120)
    private String companyName;

    @Embedded
    private ContactDetails contactDetails;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_account_id", unique = true)
    private UserAccount account;

    @OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
    private List<Sale> sales = new ArrayList<>();

    protected Customer() {
    }

    public Customer(String taxNumber, String companyName, String contactEmail, String contactPhone) {
        this(taxNumber, companyName, contactEmail, contactPhone, null);
    }

    public Customer(String taxNumber, String companyName, String contactEmail, String contactPhone,
                    UserAccount account) {
        this.taxNumber = taxNumber;
        this.companyName = companyName;
        this.contactDetails = new ContactDetails(contactEmail, contactPhone);
        this.account = account;
    }

    public Long getId() {
        return id;
    }

    public String getTaxNumber() {
        return taxNumber;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getContactEmail() {
        return contactDetails.getEmail();
    }

    public String getContactPhone() {
        return contactDetails.getPhone();
    }

    public ContactDetails getContactDetails() {
        return contactDetails;
    }

    public UserAccount getAccount() {
        return account;
    }

    public List<Sale> getSales() {
        return Collections.unmodifiableList(sales);
    }

    public void addSale(Sale sale) {
        Customer saleCustomer = sale.getCustomer();
        if (saleCustomer != this && (id == null || !id.equals(saleCustomer.getId()))) {
            throw new IllegalArgumentException("Sprzedaż musi należeć do tego klienta");
        }
        if (!sales.contains(sale)) {
            sales.add(sale);
        }
    }
}
