package com.kh.app09security1.song.service;

import com.kh.app09security1.artists.entity.ArtistEntity;
import com.kh.app09security1.artists.exception.ArtistException;
import com.kh.app09security1.artists.repository.ArtistRepository;
import com.kh.app09security1.song.dto.SongDto;
import com.kh.app09security1.song.entity.SongEntity;
import com.kh.app09security1.song.exception.SongException;
import com.kh.app09security1.song.repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class SongService {
    private final SongRepository songRepository;
    private final ArtistRepository artistRepository;

    public Long insert(SongDto dto) {
        ArtistEntity artistEntity = artistRepository.getArtist(dto.getArtistNo());
        if (artistEntity == null || "Y".equals(artistEntity.getDelYn())) {
            throw new ArtistException("[SONG-1] 아티스트를 찾을 수 없습니다. ID: " + dto.getArtistNo());
        }
        SongEntity entity = SongEntity.toEntity(dto, artistEntity);
        songRepository.insert(entity);
        return entity.getNo();
    }

    public List<SongDto> getSongList() {
        List<SongEntity> songEntityList = songRepository.getSongList();
        return songEntityList.stream().map(SongDto::toDto).toList();
    }

    public SongDto getSong(Long no) {
        SongEntity songEntity = songRepository.getSong(no);
        if (songEntity == null || "Y".equals(songEntity.getDelYn())) {
            throw new SongException("[SONG-2] 곡을 찾을 수 없습니다. ID: " + no);
        }
        return SongDto.toDto(songEntity);
    }

    public List<SongDto> getSongsByArtist(Long artistNo) {
        if (artistRepository.getArtist(artistNo) == null || "Y".equals(artistRepository.getArtist(artistNo).getDelYn())) {
            throw new ArtistException("[SONG-3] 아티스트를 찾을 수 없습니다. ID: " + artistNo);
        }
        List<SongEntity> songEntityList = songRepository.getSongsByArtist(artistNo);
        return songEntityList.stream().map(SongDto::toDto).toList();
    }

    public List<SongDto> searchSongsByTitle(String title) {
        List<SongEntity> songEntityList = songRepository.searchSongsByTitle(title);
        return songEntityList.stream().map(SongDto::toDto).toList();
    }

    public Long update(SongDto dto) {
        SongEntity songEntity = songRepository.getSong(dto.getNo());
        if (songEntity == null || "Y".equals(songEntity.getDelYn())) {
            throw new SongException("[SONG-4] 곡을 찾을 수 없습니다. ID: " + dto.getNo());
        }
        
        ArtistEntity artistEntity = artistRepository.getArtist(dto.getArtistNo());
        if (artistEntity == null || "Y".equals(artistEntity.getDelYn())) {
            throw new ArtistException("[SONG-5] 아티스트를 찾을 수 없습니다. ID: " + dto.getArtistNo());
        }
        
        songEntity.update(dto, artistEntity);
        return songEntity.getNo();
    }

    public Long delete(Long no) {
        SongEntity songEntity = songRepository.getSong(no);
        if (songEntity == null || "Y".equals(songEntity.getDelYn())) {
            throw new SongException("[SONG-6] 곡을 찾을 수 없습니다. ID: " + no);
        }
        songEntity.delete();
        return songEntity.getNo();
    }
}
