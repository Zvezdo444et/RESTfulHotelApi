package zvezdo4et.restfulapp.service;

import zvezdo4et.restfulapp.dto.HotelCreateDto;
import zvezdo4et.restfulapp.dto.HotelFullDto;
import zvezdo4et.restfulapp.dto.HotelShortDto;

import java.util.List;
import java.util.Map;

public interface IHotelService {
    List<HotelShortDto> getAllHotels();

    HotelFullDto getHotelById(Long id);

    List<HotelShortDto> searchHotels(String name, String brand, String city, String country, String[] amenities);

    HotelShortDto createHotel(HotelCreateDto hotelCreateDto);

    HotelFullDto addAmenities(Long id, List<String> amenities);

    Map<String, Long> getHistogram(String param);
}