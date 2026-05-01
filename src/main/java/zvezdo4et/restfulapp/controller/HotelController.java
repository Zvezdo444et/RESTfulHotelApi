package zvezdo4et.restfulapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import zvezdo4et.restfulapp.dto.HotelCreateDto;
import zvezdo4et.restfulapp.dto.HotelFullDto;
import zvezdo4et.restfulapp.dto.HotelShortDto;
import zvezdo4et.restfulapp.service.IHotelService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
@Tag(name = "Hotel API", description = "Поиск, создание и получение информации об отелях")
public class HotelController {
    private final IHotelService hotelService;

    @GetMapping
    @Operation(summary = "Получить все отели", description = "Возвращает список всех отелей с краткой информацией")
    public List<HotelShortDto> getAllHotels() {
        return hotelService.getAllHotels();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить отель по ID", description = "Возвращает конкретный отель с расширенной информацией")
    @ApiResponse(responseCode = "200", description = "Успешно найден")
    @ApiResponse(responseCode = "404", description = "Отель с таким ID не существует")
    public HotelFullDto getHotelById(@PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    @GetMapping("/search")
    @Operation(summary = "Поиск отелей", description = "Поиск отелей по параметрам: name, brand, city, country, amenities.")
    public List<HotelShortDto> searchHotels(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String[] amenities
    ) {
        return hotelService.searchHotels(name, brand, city, country, amenities);
    }

    @PostMapping
    @Operation(summary = "Создать новый отель", description = "Добавляет новый отель в базу данных")
    public HotelShortDto createHotel(@RequestBody HotelCreateDto hotelCreateDto) {
        return hotelService.createHotel(hotelCreateDto);
    }

    @PostMapping("/{id}/amenities")
    @Operation(summary = "Добавить удобства", description = "Добавляет список новых удобств к отелю")
    public HotelFullDto addAmenities(@PathVariable Long id, @RequestBody List<String> amenities) {
        return hotelService.addAmenities(id, amenities);
    }

    @GetMapping("/histogram/{param}")
    @Operation(summary = "Получить статистику", description = "Возвращает количество отелей, сгруппированных по выбранному параметру (city, brand, country, amenities)")
    public Map<String, Long> getHistogram(@PathVariable String param) {
        return hotelService.getHistogram(param);
    }
}