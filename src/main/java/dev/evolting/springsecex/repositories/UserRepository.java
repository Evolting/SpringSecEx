package dev.evolting.springsecex.repositories;

import dev.evolting.springsecex.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username);
}
