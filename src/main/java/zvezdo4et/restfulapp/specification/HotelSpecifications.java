package zvezdo4et.restfulapp.specification;

import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;
import zvezdo4et.restfulapp.entity.Hotel;

import java.util.Arrays;

public class HotelSpecifications {

    public static Specification<Hotel> hasName(String name) {
        return (root, query, cb) -> name == null ? null :
                cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Hotel> hasBrand(String brand) {
        return (root, query, cb) -> brand == null ? null :
                cb.equal(cb.lower(root.get("brand")), brand.toLowerCase());
    }

    public static Specification<Hotel> hasCity(String city) {
        return (root, query, cb) -> city == null ? null :
                cb.equal(cb.lower(root.get("address").get("city")), city.toLowerCase());
    }

    public static Specification<Hotel> hasCountry(String country) {
        return (root, query, cb) -> country == null ? null :
                cb.equal(cb.lower(root.get("address").get("country")), country.toLowerCase());
    }

    public static Specification<Hotel> hasAmenities(String[] amenities) {
        return (root, query, cb) -> {
            if (amenities == null || amenities.length == 0) return null;
            Join<Hotel, String> amenitiesJoin = root.join("amenities");
            String[] lowerAmenities = Arrays.stream(amenities)
                    .map(String::toLowerCase)
                    .toArray(String[]::new);

            return cb.lower(amenitiesJoin).in((Object[]) lowerAmenities);
        };
    }
}