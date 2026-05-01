package zvezdo4et.restfulapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record HotelShortDto(
        @Schema(description = "Айди отеля")
        Long id,

        @Schema(description = "Название отеля")
        String name,

        @Schema(description = "Описание отеля")
        String description,

        @Schema(description = "Адрес отеля")
        String address,

        @Schema(description = "Телефон отеля")
        String phone
) {
}