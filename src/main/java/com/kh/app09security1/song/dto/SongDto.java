package com.kh.app09security1.song.dto;

import com.kh.app09security1.song.entity.SongEntity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SongDto {
    private Long no;
    private String title;
    private String album;
    private Integer releaseYear;
    private Integer duration;
    
    private Long artistNo;
    private String artistName;
    
    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static SongDto toDto(SongEntity entity) {
        SongDto dto = new SongDto();
        dto.no = entity.getNo();
        dto.title = entity.getTitle();
        dto.album = entity.getAlbum();
        dto.releaseYear = entity.getReleaseYear();
        dto.duration = entity.getDuration();
        dto.artistNo = entity.getArtist().getNo();
        dto.artistName = entity.getArtist().getName();
        dto.delYn = entity.getDelYn();
        dto.createdAt = entity.getCreatedAt();
        dto.updatedAt = entity.getUpdatedAt();
        return dto;
    }
}
