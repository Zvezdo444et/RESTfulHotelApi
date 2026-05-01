package zvezdo4et.restfulapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Set;

@Schema(description = "Полная информация об отеле")
public record HotelFullDto(
        @Schema(description = "Айди отеля")
        Long id,

        @Schema(description = "Название отеля")
        String name,

        @Schema(description = "Описание отеля")
        String description,

        @Schema(description = "Бренд отеля")
        String brand,

        @Schema(description = "Адрес отеля")
        AddressDto address,

        @Schema(description = "Контактная информация")
        ContactsDto contacts,

        @Schema(description = "Время заселения и выезда")
        ArrivalTimeDto arrivalTime,

        @Schema(description = "Список удобств")
        Set<String> amenities
) {
    public record AddressDto(
            @Schema(description = "Номер дома") Integer houseNumber,
            @Schema(description = "Улица") String street,
            @Schema(description = "Город") String city,
            @Schema(description = "Страна") String country,
            @Schema(description = "Почтовый индекс") String postCode
    ) {
    }

    public record ContactsDto(
            @Schema(description = "Номер телефона отеля") String phone,
            @Schema(description = "Электронная почта отеля") String email
    ) {
    }

    public record ArrivalTimeDto(
            @Schema(description = "Время заселения") String checkIn,
            @Schema(description = "Время выезда") String checkOut
    ) {
    }
}