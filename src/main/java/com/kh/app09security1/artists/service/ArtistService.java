package com.kh.app09security1.artists.service;

import com.kh.app09security1.artists.dto.ArtistDto;
import com.kh.app09security1.artists.entity.ArtistEntity;
import com.kh.app09security1.artists.exception.ArtistException;
import com.kh.app09security1.artists.repository.ArtistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ArtistService {
    private final ArtistRepository artistRepository;

    public Long insert(ArtistDto dto) {
        if (artistRepository.existsByName(dto.getName())) {
            throw new ArtistException("[ARTIST-1] 이미 존재하는 아티스트 이름입니다: " + dto.getName());
        }
        ArtistEntity entity = ArtistEntity.toEntity(dto);
        artistRepository.insert(entity);
        return entity.getNo();
    }

    public List<ArtistDto> getArtistList() {
        List<ArtistEntity> artistEntityList = artistRepository.getArtistList();
        return artistEntityList.stream().map(ArtistDto::toDto).toList();
    }

    public ArtistDto getArtist(Long no) {
        ArtistEntity artistEntity = artistRepository.getArtist(no);
        if (artistEntity == null || "Y".equals(artistEntity.getDelYn())) {
            throw new ArtistException("[ARTIST-2] 아티스트를 찾을 수 없습니다. ID: " + no);
        }
        return ArtistDto.toDto(artistEntity);
    }

    public Long update(ArtistDto dto) {
        ArtistEntity artistEntity = artistRepository.getArtist(dto.getNo());
        if (artistEntity == null || "Y".equals(artistEntity.getDelYn())) {
            throw new ArtistException("[ARTIST-3] 아티스트를 찾을 수 없습니다. ID: " + dto.getNo());
        }
        artistEntity.update(dto);
        return artistEntity.getNo();
    }

    public Long delete(Long no) {
        ArtistEntity artistEntity = artistRepository.getArtist(no);
        if (artistEntity == null || "Y".equals(artistEntity.getDelYn())) {
            throw new ArtistException("[ARTIST-4] 아티스트를 찾을 수 없습니다. ID: " + no);
        }
        artistEntity.delete();
        return artistEntity.getNo();
    }
}
