package com.kh.app09security1.artists.entity;

import com.kh.app09security1.artists.dto.ArtistDto;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ARTISTS")
@Getter
public class ArtistEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;

    @Column(nullable = false, unique = true)
    private String name;

    private String genre;
    private String country;

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<com.kh.app09security1.song.entity.SongEntity> songs;

    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ArtistEntity() {
        this.delYn = "N";
        this.createdAt = LocalDateTime.now();
    }

    public static ArtistEntity toEntity(ArtistDto dto) {
        ArtistEntity entity = new ArtistEntity();
        entity.name = dto.getName();
        entity.genre = dto.getGenre();
        entity.country = dto.getCountry();
        return entity;
    }

    public void delete() {
        this.delYn = "Y";
        this.updatedAt = LocalDateTime.now();
    }

    public void update(ArtistDto dto) {
        this.name = dto.getName();
        this.genre = dto.getGenre();
        this.country = dto.getCountry();
        this.updatedAt = LocalDateTime.now();
    }
}
