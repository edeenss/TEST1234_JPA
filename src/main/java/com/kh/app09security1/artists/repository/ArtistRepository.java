package com.kh.app09security1.artists.repository;

import com.kh.app09security1.artists.entity.ArtistEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ArtistRepository {
    private final EntityManager em;

    public void insert(ArtistEntity entity) {
        em.persist(entity);
    }

    public List<ArtistEntity> getArtistList() {
        String jpql = "select a from ArtistEntity a where a.delYn = 'N' order by a.no desc";
        return em.createQuery(jpql, ArtistEntity.class).getResultList();
    }

    public ArtistEntity getArtist(Long no) {
        return em.find(ArtistEntity.class, no);
    }

    public boolean existsByName(String name) {
        String jpql = "select count(a) from ArtistEntity a where a.name = :name and a.delYn = 'N'";
        Long count = em.createQuery(jpql, Long.class)
                .setParameter("name", name)
                .getSingleResult();
        return count > 0;
    }
}
