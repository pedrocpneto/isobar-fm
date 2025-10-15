package br.com.pedrocpneto.isobarfm;

import br.com.pedrocpneto.isobarfm.dto.BandAlbumDTO;
import br.com.pedrocpneto.isobarfm.dto.BandDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BandsService {
    private final BandsApiClient apiClient;

    @Cacheable("bands") // TODO Improve cache
    public List<BandDTO> listAllBands(String name, BandSort sort) {
        return apiClient.listAllBands()
                .stream()
                .filter(band -> band.name().startsWith(name))
                .sorted(sort.comparator)
                .toList();
    }

    @Cacheable("bandById")
    public BandAlbumDTO findById(UUID id) {
        var bandDTO = apiClient.findBandById(id); // TODO validate if exists
        return BandAlbumDTO.from(bandDTO, bandDTO.albums().stream().map(apiClient::findAlbumById).toList()); // TODO multiple requests
    }

    @RequiredArgsConstructor
    public enum BandSort {
        BY_POPULARITY(Comparator.comparing(BandDTO::numPlays).reversed()),
        BY_NAME(Comparator.comparing(BandDTO::name));

        public final Comparator<BandDTO> comparator;
    }
}
