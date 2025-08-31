package com.kh.app09security1.song.api;

import com.kh.app09security1.song.dto.SongDto;
import com.kh.app09security1.song.service.SongService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/songs")
@RequiredArgsConstructor
public class SongApiController {
    private final SongService songService;

    @PostMapping("insert")
    public Long insert(@RequestBody SongDto dto) {
        return songService.insert(dto);
    }

    @GetMapping
    public List<SongDto> getSongList() {
        return songService.getSongList();
    }

    @GetMapping("{no}")
    public SongDto getSong(@PathVariable Long no) {
        return songService.getSong(no);
    }

    @GetMapping("artist/{artistNo}")
    public List<SongDto> getSongsByArtist(@PathVariable Long artistNo) {
        return songService.getSongsByArtist(artistNo);
    }

    @GetMapping("search")
    public List<SongDto> searchSongsByTitle(@RequestParam String title) {
        return songService.searchSongsByTitle(title);
    }

    @PutMapping
    public Long update(@RequestBody SongDto dto) {
        return songService.update(dto);
    }

    @DeleteMapping("{no}")
    public Long delete(@PathVariable Long no) {
        return songService.delete(no);
    }
}
