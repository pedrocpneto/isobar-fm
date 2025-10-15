package br.com.pedrocpneto.isobarfm.dto;

import java.time.Instant;
import java.util.UUID;

public record AlbumDTO(
        String name,
        UUID id,
        Instant releaseDate,
        String image,
        BandDTO band
) {
}
