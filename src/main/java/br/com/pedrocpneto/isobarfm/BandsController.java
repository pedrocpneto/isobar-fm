package br.com.pedrocpneto.isobarfm;

import br.com.pedrocpneto.isobarfm.dto.BandAlbumDTO;
import br.com.pedrocpneto.isobarfm.dto.BandDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/bands")
@RequiredArgsConstructor
public class BandsController {
    private final BandsService bandsService;

    @GetMapping
    public List<BandDTO> listAllBands(@RequestParam(required = false, defaultValue = "") String name,
                                      @RequestParam(required = false, defaultValue = "BY_POPULARITY") BandsService.BandSort sort) {
        return bandsService.listAllBands(name , sort);
    }

    @GetMapping("/{id}")
    public BandAlbumDTO findById(@PathVariable("id") UUID id) {
        return bandsService.findById(id);
    }
}
