package dev.guhs.challenge.repository;

import dev.guhs.challenge.model.AuthToken;
import dev.guhs.challenge.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<AuthToken, String> {
    boolean findByToken(AuthToken token);
    List<AuthToken> user(User user);
    Optional<AuthToken> findByUser(User user);
    void deleteByUser(User user);
}
