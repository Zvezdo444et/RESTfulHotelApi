package zvezdo4et.restfulapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import zvezdo4et.restfulapp.dto.HotelCreateDto;
import zvezdo4et.restfulapp.dto.HotelShortDto;
import zvezdo4et.restfulapp.entity.Hotel;
import zvezdo4et.restfulapp.mapper.HotelMapper;
import zvezdo4et.restfulapp.repository.HotelRepository;
import zvezdo4et.restfulapp.service.HotelService;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository repository;

    @Mock
    private HotelMapper mapper;

    @InjectMocks
    private HotelService hotelService;

    private Hotel hotel;
    private HotelShortDto shortDto;

    @BeforeEach
    void setUp() {
        hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("Test Hotel");

        shortDto = new HotelShortDto(1L, "Test Hotel", "desc", "address", "+123");
    }

    @Test
    void shouldReturnAllHotels() {
        when(repository.findAll()).thenReturn(List.of(hotel));
        when(mapper.toShortDto(hotel)).thenReturn(shortDto);

        List<HotelShortDto> result = hotelService.getAllHotels();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).name()).isEqualTo("Test Hotel");
    }

    @Test
    void shouldThrowExceptionWhenHotelNotFound() {
        when(repository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> hotelService.getHotelById(999L))
                .isInstanceOf(ResponseStatusException.class);
    }

    @Test
    void shouldCreateHotel() {
        HotelCreateDto createDto = mock(HotelCreateDto.class);
        when(mapper.toEntity(createDto)).thenReturn(hotel);
        when(repository.save(any(Hotel.class))).thenReturn(hotel);
        when(mapper.toShortDto(hotel)).thenReturn(shortDto);

        HotelShortDto result = hotelService.createHotel(createDto);

        assertThat(result).isNotNull();
        verify(repository).save(any(Hotel.class));
    }
}