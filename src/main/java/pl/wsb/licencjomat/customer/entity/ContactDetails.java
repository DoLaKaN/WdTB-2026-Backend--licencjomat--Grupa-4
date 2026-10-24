package pl.wsb.licencjomat.customer.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ContactDetails {

    @Column(name = "contact_email", nullable = false, length = 120)
    private String email;

    @Column(name = "contact_phone", length = 20)
    private String phone;

    protected ContactDetails() {
    }

    public ContactDetails(String email, String phone) {
        this.email = email;
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
