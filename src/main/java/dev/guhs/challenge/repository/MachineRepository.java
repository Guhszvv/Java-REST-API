package dev.guhs.challenge.repository;

import dev.guhs.challenge.model.Machine;
import dev.guhs.challenge.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MachineRepository extends JpaRepository<Machine, Long> {
    Optional<Machine> findByName(String name);
}
