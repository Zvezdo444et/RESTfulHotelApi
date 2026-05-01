package zvezdo4et.restfulapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Объект для создания нового отеля")
public record HotelCreateDto(
        @Schema(description = "Название отеля", example = "DoubleTree by Hilton Minsk")
        String name,

        @Schema(description = "Описание отеля", example = "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms...")
        String description,

        @Schema(description = "Бренд отеля", example = "Hilton")
        String brand,

        @Schema(description = "Адрес отеля")
        AddressDto address,

        @Schema(description = "Контактная информация")
        ContactsDto contacts,

        @Schema(description = "Время заселения и выезда")
        ArrivalTimeDto arrivalTime
) {
    public record AddressDto(
            @Schema(description = "Номер дома", example = "9") Integer houseNumber,
            @Schema(description = "Улица", example = "Pobediteley Avenue") String street,
            @Schema(description = "Город", example = "Minsk") String city,
            @Schema(description = "Страна", example = "Belarus") String country,
            @Schema(description = "Почтовый индекс", example = "220004") String postCode
    ) {
    }

    public record ContactsDto(
            @Schema(description = "Номер телефона отеля", example = "+375 17 309-80-00") String phone,
            @Schema(description = "Электронная почта отеля", example = "doubletreeminsk.info@hilton.com") String email
    ) {
    }

    public record ArrivalTimeDto(
            @Schema(description = "Время заселения", example = "14:00") String checkIn,
            @Schema(description = "Время выезда", example = "12:00") String checkOut
    ) {
    }
}