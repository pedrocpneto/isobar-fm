package br.com.pedrocpneto.isobarfm;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;

public class BandsApiClient {
    public List<BandDTO> listAllBands() {
        return RestClient.builder()
                .baseUrl("https://bands-api.vercel.app/api")
                .build()
                .get()
                .uri("/bands")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}
