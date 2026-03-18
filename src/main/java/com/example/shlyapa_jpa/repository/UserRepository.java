package com.example.shlyapa_jpa.repository;

import com.example.shlyapa_jpa.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {  // ← Важно: User, Long

    Optional<User> findByEmail(String email);

    List<User> findByNameContaining(String namePart);
}