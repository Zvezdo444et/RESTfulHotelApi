package zvezdo4et.restfulapp.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class Address {
    private Integer houseNumber;
    private String street;
    private String city;
    private String postCode;
    private String country;
}