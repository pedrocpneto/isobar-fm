package br.com.pedrocpneto.isobarfm;

import br.com.pedrocpneto.isobarfm.dto.AlbumDTO;
import br.com.pedrocpneto.isobarfm.dto.BandDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.UUID;

@Component
public class BandsApiClient {

    private final RestClient client = RestClient.builder()
            .baseUrl("https://bands-api.vercel.app/api")
            .build();

    public List<BandDTO> listAllBands() {
        return client
                .get()
                .uri("/bands")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public BandDTO findBandById(UUID id) {
        return client
                .get()
                .uri("/bands/{id}", id)
                .retrieve()
                .body(BandDTO.class);
    }

    public List<AlbumDTO> listAllAlbums() {
        return client
                .get()
                .uri("/albums")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public AlbumDTO findAlbumById(UUID id) {
        return client
                .get()
                .uri("/albums/{id}", id)
                .retrieve()
                .body(AlbumDTO.class);
    }


}
