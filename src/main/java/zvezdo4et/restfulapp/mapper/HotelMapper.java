package zvezdo4et.restfulapp.mapper;

import org.springframework.stereotype.Component;
import zvezdo4et.restfulapp.dto.HotelCreateDto;
import zvezdo4et.restfulapp.dto.HotelFullDto;
import zvezdo4et.restfulapp.dto.HotelShortDto;
import zvezdo4et.restfulapp.entity.Hotel;

@Component
public class HotelMapper {
    public HotelShortDto toShortDto(Hotel hotel) {
        var addr = hotel.getAddress();
        String addressString = String.format("%d %s, %s, %s, %s",
                addr.getHouseNumber(), addr.getStreet(), addr.getCity(),
                addr.getPostCode(), addr.getCountry());

        return new HotelShortDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                addressString,
                hotel.getPhone()
        );
    }

    public HotelFullDto toFullDto(Hotel hotel) {
        HotelFullDto.AddressDto addressDto = null;
        if (hotel.getAddress() != null) {
            var addr = hotel.getAddress();
            addressDto = new HotelFullDto.AddressDto(
                    addr.getHouseNumber(),
                    addr.getStreet(),
                    addr.getCity(),
                    addr.getCountry(),
                    addr.getPostCode()
            );
        }

        var contactsDto = new HotelFullDto.ContactsDto(
                hotel.getPhone(),
                hotel.getEmail()
        );

        var arrivalTimeDto = new HotelFullDto.ArrivalTimeDto(
                hotel.getCheckIn(),
                hotel.getCheckOut()
        );

        return new HotelFullDto(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getBrand(),
                addressDto,
                contactsDto,
                arrivalTimeDto,
                hotel.getAmenities()
        );
    }

    public Hotel toEntity(HotelCreateDto dto) {
        Hotel hotel = new Hotel();
        hotel.setName(dto.name());
        hotel.setDescription(dto.description());
        hotel.setBrand(dto.brand());

        if (dto.address() != null) {
            var address = new zvezdo4et.restfulapp.entity.Address();
            address.setHouseNumber(dto.address().houseNumber());
            address.setStreet(dto.address().street());
            address.setCity(dto.address().city());
            address.setCountry(dto.address().country());
            address.setPostCode(dto.address().postCode());
            hotel.setAddress(address);
        }

        if (dto.contacts() != null) {
            hotel.setPhone(dto.contacts().phone());
            hotel.setEmail(dto.contacts().email());
        }

        if (dto.arrivalTime() != null) {
            hotel.setCheckIn(dto.arrivalTime().checkIn());
            hotel.setCheckOut(dto.arrivalTime().checkOut());
        }

        return hotel;
    }
}