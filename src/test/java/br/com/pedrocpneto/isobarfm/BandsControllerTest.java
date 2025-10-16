package br.com.pedrocpneto.isobarfm;

import br.com.pedrocpneto.isobarfm.dto.BandDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BandsController.class)
@Import(BandsService.class)
public class BandsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BandsApiClient apiClient;

    @Test
    public void testReturnBandList() throws Exception {
        List<BandDTO> bandlist = List.of(createBandDTO());
        when(apiClient.listAllBands()).thenReturn(bandlist);

        mockMvc.perform(get("/bands"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(bandlist.size()));
    }

    private BandDTO createBandDTO() {
        return new BandDTO(
                "The Test Band",
                "https://localhost/test.jpg",
                "Rock",
                "A band for testing",
                42,
                UUID.fromString("5aedd35f-e19e-4c2f-bb8a-666a19702e2e"),
                Stream.of(
                        "e0136c40-80ea-4abe-b0e7-f95f1c9a3b48",
                        "89e6315d-e1d3-4a98-98f4-00ae4867b583",
                        "bee2ccd3-a1ba-4799-bf47-39e7ab5d9e4a"
                ).map(UUID::fromString).toList());
    }
}
