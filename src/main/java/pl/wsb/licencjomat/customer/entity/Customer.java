package pl.wsb.licencjomat.customer.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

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

    protected Customer() {
    }

    public Customer(String taxNumber, String companyName, String contactEmail, String contactPhone) {
        this.taxNumber = taxNumber;
        this.companyName = companyName;
        this.contactDetails = new ContactDetails(contactEmail, contactPhone);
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
}
