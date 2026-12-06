package com.note.taking.dao;

import com.note.taking.models.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Optional;

@Repository
public interface SessionDTO extends JpaRepository<Session, Long> {
    @Query("select s from Session s join fetch s.users " +
            "where s.hash_id = :hash and s.expires_at > :now")
    Optional<Session> findActive(@Param("hash") String hash, @Param("now") Instant now);
}
