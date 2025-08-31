package com.kh.app09security1.song.repository;

import com.kh.app09security1.song.entity.SongEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class SongRepository {
    private final EntityManager em;

    public void insert(SongEntity entity) {
        em.persist(entity);
    }

    public List<SongEntity> getSongList() {
        String jpql = "select s from SongEntity s where s.delYn = 'N' order by s.no desc";
        return em.createQuery(jpql, SongEntity.class).getResultList();
    }

    public SongEntity getSong(Long no) {
        return em.find(SongEntity.class, no);
    }

    public List<SongEntity> getSongsByArtist(Long artistNo) {
        String jpql = "select s from SongEntity s where s.artist.no = :artistNo and s.delYn = 'N' order by s.no desc";
        return em.createQuery(jpql, SongEntity.class)
                .setParameter("artistNo", artistNo)
                .getResultList();
    }

    public List<SongEntity> searchSongsByTitle(String title) {
        String jpql = "select s from SongEntity s where s.title like :title and s.delYn = 'N' order by s.no desc";
        return em.createQuery(jpql, SongEntity.class)
                .setParameter("title", "%" + title + "%")
                .getResultList();
    }
}
