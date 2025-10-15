package br.com.pedrocpneto.isobarfm.dto;

import java.util.UUID;

public record AlbumTrackDTO(
        String name,
        int duration,
        UUID id
) {
}
