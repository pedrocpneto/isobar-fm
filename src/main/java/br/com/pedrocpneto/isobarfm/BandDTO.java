package br.com.pedrocpneto.isobarfm;

import java.util.List;
import java.util.UUID;

public record BandDTO(String name,
                      String image,
                      String genre,
                      String biography,
                      int numPlays,
                      UUID id,
                      List<UUID> albums) {
}
