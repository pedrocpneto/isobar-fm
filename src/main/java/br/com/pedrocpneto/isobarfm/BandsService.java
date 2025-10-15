package br.com.pedrocpneto.isobarfm;

import br.com.pedrocpneto.isobarfm.dto.BandDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BandsService {
    private final BandsApiClient apiClient;

    public List<BandDTO> listAllBands(String name, BandSort sort) {
        return apiClient.listAllBands()
                .stream()
                .filter(band -> band.name().startsWith(name))
                .sorted(sort.comparator)
                .toList();
    }

    @RequiredArgsConstructor
    public enum BandSort {
        BY_POPULARITY(Comparator.comparing(BandDTO::numPlays).reversed()),
        BY_NAME(Comparator.comparing(BandDTO::name));

        public final Comparator<BandDTO> comparator;
    }
}
