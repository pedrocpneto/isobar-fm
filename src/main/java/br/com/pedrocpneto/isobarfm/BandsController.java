package br.com.pedrocpneto.isobarfm;

import br.com.pedrocpneto.isobarfm.dto.BandDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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
}
