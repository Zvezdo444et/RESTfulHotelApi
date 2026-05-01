package zvezdo4et.restfulapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import zvezdo4et.restfulapp.dto.HotelCreateDto;
import zvezdo4et.restfulapp.dto.HotelFullDto;
import zvezdo4et.restfulapp.dto.HotelShortDto;
import zvezdo4et.restfulapp.entity.Address;
import zvezdo4et.restfulapp.entity.Hotel;
import zvezdo4et.restfulapp.mapper.HotelMapper;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class HotelMapperTest {

    private HotelMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new HotelMapper();
    }

    @Test
    void shouldMapHotelToShortDto() {
        Hotel hotel = createTestHotel();

        HotelShortDto dto = mapper.toShortDto(hotel);

        assertThat(dto.id()).isEqualTo(1L);
        assertThat(dto.name()).isEqualTo("Test Hotel");
        assertThat(dto.description()).isEqualTo("Test description");
        assertThat(dto.phone()).isEqualTo("+375291234567");
        assertThat(dto.address()).contains("9 Test Street, Minsk, 220004, Belarus");
    }

    @Test
    void shouldMapHotelToFullDto() {
        Hotel hotel = createTestHotel();
        hotel.setAmenities(Set.of("WiFi", "Parking"));

        HotelFullDto dto = mapper.toFullDto(hotel);

        assertThat(dto.id()).isEqualTo(1L);
        assertThat(dto.name()).isEqualTo("Test Hotel");
        assertThat(dto.brand()).isEqualTo("TestBrand");
        assertThat(dto.amenities()).containsExactlyInAnyOrder("WiFi", "Parking");
        assertThat(dto.address().city()).isEqualTo("Minsk");
    }

    @Test
    void shouldMapCreateDtoToEntity() {
        HotelCreateDto createDto = createTestCreateDto();

        Hotel hotel = mapper.toEntity(createDto);

        assertThat(hotel.getName()).isEqualTo("Test Hotel");
        assertThat(hotel.getBrand()).isEqualTo("TestBrand");
        assertThat(hotel.getAddress().getCity()).isEqualTo("Minsk");
        assertThat(hotel.getPhone()).isEqualTo("+375291234567");
        assertThat(hotel.getCheckIn()).isEqualTo("14:00");
    }

    private Hotel createTestHotel() {
        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("Test Hotel");
        hotel.setDescription("Test description");
        hotel.setBrand("TestBrand");
        hotel.setPhone("+375291234567");
        hotel.setEmail("test@hotel.com");
        hotel.setCheckIn("14:00");
        hotel.setCheckOut("12:00");

        Address address = new Address();
        address.setHouseNumber(9);
        address.setStreet("Test Street");
        address.setCity("Minsk");
        address.setCountry("Belarus");
        address.setPostCode("220004");
        hotel.setAddress(address);

        return hotel;
    }

    private HotelCreateDto createTestCreateDto() {
        return new HotelCreateDto(
                "Test Hotel",
                "Test description",
                "TestBrand",
                new HotelCreateDto.AddressDto(9, "Test Street", "Minsk", "Belarus", "220004"),
                new HotelCreateDto.ContactsDto("+375291234567", "test@hotel.com"),
                new HotelCreateDto.ArrivalTimeDto("14:00", "12:00")
        );
    }
}