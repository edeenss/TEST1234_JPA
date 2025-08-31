package com.kh.app09security1.artists.dto;

import com.kh.app09security1.artists.entity.ArtistEntity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ArtistDto {
    private Long no;
    private String name;
    private String genre;
    private String country;
    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static ArtistDto toDto(ArtistEntity entity) {
        ArtistDto dto = new ArtistDto();
        dto.no = entity.getNo();
        dto.name = entity.getName();
        dto.genre = entity.getGenre();
        dto.country = entity.getCountry();
        dto.delYn = entity.getDelYn();
        dto.createdAt = entity.getCreatedAt();
        dto.updatedAt = entity.getUpdatedAt();
        return dto;
    }
}
