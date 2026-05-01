package zvezdo4et.restfulapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@Sql(scripts = "/test-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
@Sql(scripts = "/clean-data.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD)
class HotelControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldGetAllHotels() throws Exception {
        mockMvc.perform(get("/hotels"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldGetHotelById() throws Exception {
        mockMvc.perform(get("/hotels/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").isNotEmpty())
                .andExpect(jsonPath("$.id").value(10));
    }

    @Test
    void shouldReturn404WhenHotelNotFound() throws Exception {
        mockMvc.perform(get("/hotels/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateHotel() throws Exception {
        String newHotelJson = """
                {
                    "name": "Test New Hotel",
                    "description": "Test desc",
                    "brand": "TestBrand",
                    "address": {
                        "houseNumber": 10,
                        "street": "Test St",
                        "city": "Frankfurt",
                        "country": "Germany",
                        "postCode": "60311"
                    },
                    "contacts": {
                        "phone": "+49123456789",
                        "email": "test@hotel.de"
                    },
                    "arrivalTime": {
                        "checkIn": "15:00",
                        "checkOut": "11:00"
                    }
                }
                """;

        mockMvc.perform(post("/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newHotelJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test New Hotel"))
                .andExpect(jsonPath("$.id").exists());
    }
}