package br.com.pedrocpneto.isobarfm.dto;

import java.util.List;
import java.util.UUID;

// TODO separate DTOs for responses and improve itgst
public record BandAlbumDTO(
        String name,
        String image,
        String genre,
        String biography,
        int numPlays,
        UUID id,
        List<AlbumDTO> albums
) {
    public static BandAlbumDTO from(BandDTO bandDTO, List<AlbumDTO> albums) {
        return new BandAlbumDTO(bandDTO.name(), bandDTO.image(), bandDTO.biography(), bandDTO.genre(),
                bandDTO.numPlays(), bandDTO.id(), albums);
    }
}
