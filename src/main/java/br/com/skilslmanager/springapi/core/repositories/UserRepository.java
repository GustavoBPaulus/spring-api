package br.com.skilslmanager.springapi.core.repositories;

import br.com.skilslmanager.springapi.core.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
