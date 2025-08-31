package com.kh.app09security1.song.entity;

import com.kh.app09security1.artists.entity.ArtistEntity;
import com.kh.app09security1.song.dto.SongDto;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "SONGS")
@Getter
public class SongEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;

    @Column(nullable = false)
    private String title;

    private String album;
    private Integer releaseYear;
    private Integer duration; // 초 단위

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artistNo", nullable = false)
    private ArtistEntity artist;

    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public SongEntity() {
        this.delYn = "N";
        this.createdAt = LocalDateTime.now();
    }

    public static SongEntity toEntity(SongDto dto, ArtistEntity artistEntity) {
        SongEntity entity = new SongEntity();
        entity.title = dto.getTitle();
        entity.album = dto.getAlbum();
        entity.releaseYear = dto.getReleaseYear();
        entity.duration = dto.getDuration();
        entity.artist = artistEntity;
        return entity;
    }

    public void delete() {
        this.delYn = "Y";
        this.updatedAt = LocalDateTime.now();
    }

    public void update(SongDto dto, ArtistEntity artistEntity) {
        this.title = dto.getTitle();
        this.album = dto.getAlbum();
        this.releaseYear = dto.getReleaseYear();
        this.duration = dto.getDuration();
        this.artist = artistEntity;
        this.updatedAt = LocalDateTime.now();
    }
}
