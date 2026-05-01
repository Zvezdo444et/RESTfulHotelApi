package zvezdo4et.restfulapp.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import zvezdo4et.restfulapp.dto.HotelCreateDto;
import zvezdo4et.restfulapp.dto.HotelFullDto;
import zvezdo4et.restfulapp.dto.HotelShortDto;
import zvezdo4et.restfulapp.entity.Hotel;
import zvezdo4et.restfulapp.mapper.HotelMapper;
import zvezdo4et.restfulapp.repository.HotelRepository;
import zvezdo4et.restfulapp.specification.HotelSpecifications;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelService implements IHotelService {
    private final HotelRepository repository;
    private final HotelMapper mapper;

    @Override
    public List<HotelShortDto> getAllHotels() {
        return repository.findAll().stream()
                .map(mapper::toShortDto)
                .toList();
    }

    @Override
    public HotelFullDto getHotelById(Long id) {
        return repository.findById(id)
                .map(mapper::toFullDto)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Hotel not found with id: " + id));
    }

    @Override
    public List<HotelShortDto> searchHotels(String name, String brand, String city, String country, String[] amenities) {
        Specification<Hotel> spec = Specification.where(HotelSpecifications.hasName(name))
                .and(HotelSpecifications.hasBrand(brand))
                .and(HotelSpecifications.hasCity(city))
                .and(HotelSpecifications.hasCountry(country))
                .and(HotelSpecifications.hasAmenities(amenities));

        return repository.findAll(spec).stream()
                .distinct()
                .map(mapper::toShortDto)
                .toList();
    }

    @Override
    public HotelShortDto createHotel(HotelCreateDto dto) {
        Hotel hotel = mapper.toEntity(dto);
        Hotel savedHotel = repository.save(hotel);
        return mapper.toShortDto(savedHotel);
    }

    @Override
    @Transactional
    public HotelFullDto addAmenities(Long id, List<String> amenities) {
        Hotel hotel = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Hotel not found with id: " + id));

        hotel.getAmenities().addAll(amenities);
        Hotel savedHotel = repository.save(hotel);

        return mapper.toFullDto(savedHotel);
    }

    public Map<String, Long> getHistogram(String param) {
        List<Object[]> data;

        switch (param.toLowerCase()) {
            case "brand" -> data = repository.countByBrand();
            case "city" -> data = repository.countByCity();
            case "country" -> data = repository.countByCountry();
            case "amenities" -> data = repository.countByAmenities();
            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid parameter: " + param);
        }

        return data.stream()
                .filter(row -> row[0] != null)
                .collect(Collectors.toMap(
                        row -> (String) row[0],
                        row -> (Long) row[1]
                ));
    }
}