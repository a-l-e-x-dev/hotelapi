package com.example.hotelapi.repository.specification;

import com.example.hotelapi.entity.Hotel;
import jakarta.persistence.criteria.Expression;
import org.springframework.data.jpa.domain.Specification;

import java.util.Collection;
import java.util.List;

public class HotelSpecifications {

    public static Specification<Hotel> buildSearchSpecification(
            String name, String brand, String city, String country, List<String> amenities) {

        return (root, query, cb) -> {
            query.distinct(true);

            var predicates = cb.conjunction();

            if (name != null && !name.isBlank()) {
                predicates = cb.and(predicates, cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }
            if (brand != null && !brand.isBlank()) {
                predicates = cb.and(predicates, cb.like(cb.lower(root.get("brand")), "%" + brand.toLowerCase() + "%"));
            }
            if (city != null && !city.isBlank()) {
                predicates = cb.and(predicates, cb.like(cb.lower(root.get("address").get("city")), "%" + city.toLowerCase() + "%"));
            }
            if (country != null && !country.isBlank()) {
                predicates = cb.and(predicates, cb.like(cb.lower(root.get("address").get("country")), "%" + country.toLowerCase() + "%"));
            }
            if (amenities != null && !amenities.isEmpty()) {
                for (String amenity : amenities) {
                    Expression<Collection<String>> amenitiesPath = root.get("amenities");
                    predicates = cb.and(predicates, cb.isMember(amenity, amenitiesPath));
                }
            }

            return predicates;
        };
    }
}