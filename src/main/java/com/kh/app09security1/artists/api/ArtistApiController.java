package com.kh.app09security1.artists.api;

import com.kh.app09security1.artists.dto.ArtistDto;
import com.kh.app09security1.artists.service.ArtistService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/artists")
@RequiredArgsConstructor
public class ArtistApiController {
    private final ArtistService artistService;

    @PostMapping("insert")
    public Long insert(@RequestBody ArtistDto dto) {
        return artistService.insert(dto);
    }

    @GetMapping
    public List<ArtistDto> getArtistList() {
        return artistService.getArtistList();
    }

    @GetMapping("{no}")
    public ArtistDto getArtist(@PathVariable Long no) {
        return artistService.getArtist(no);
    }

    @PutMapping
    public Long update(@RequestBody ArtistDto dto) {
        return artistService.update(dto);
    }

    @DeleteMapping("{no}")
    public Long delete(@PathVariable Long no) {
        return artistService.delete(no);
    }
}
