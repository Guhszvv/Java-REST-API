package dev.guhs.challenge.repository;

import dev.guhs.challenge.model.Machine;
import dev.guhs.challenge.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface MachineRepository extends JpaRepository<Machine, Long> {
    Optional<Machine> findByName(String name);
    List<Machine> findByOwner(User owner);

    @Transactional
    void deleteMachineByOwnerAndName(User owner, String name);

    Optional<Machine> findByOwnerAndName(User owner, String name);
}
