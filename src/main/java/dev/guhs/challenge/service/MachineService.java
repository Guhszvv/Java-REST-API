package dev.guhs.challenge.service;

import dev.guhs.challenge.dto.UpdateMachineRequest;
import dev.guhs.challenge.model.AuthToken;
import dev.guhs.challenge.model.Machine;
import dev.guhs.challenge.model.User;
import dev.guhs.challenge.repository.MachineRepository;
import dev.guhs.challenge.repository.TokenRepository;
import dev.guhs.challenge.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MachineService {
    private final MachineRepository machineRepository;
    private final TokenRepository tokenRepository;

    public MachineService(MachineRepository machineRepository, UserRepository userRepository, TokenRepository tokenRepository) {
        this.machineRepository = machineRepository;
        this.tokenRepository = tokenRepository;
    }

    public ResponseEntity<Object> registerMachine(Machine machine, String token) {
        AuthToken authToken = tokenRepository.findByToken(token.substring(7))
                .orElseThrow(() -> new RuntimeException("Token inválido"));
        User owner = authToken.getUser();
        Machine newMachine = new Machine(machine.getName(), machine.getType(), owner);
        this.machineRepository.save(newMachine);
        return ResponseEntity.ok(newMachine);
    }

    public ResponseEntity<Object> listMachines(String token) {
        AuthToken authToken = tokenRepository.findByToken(token.substring(7))
                .orElseThrow(() -> new RuntimeException("Token inválido"));
        User owner = authToken.getUser();
        List<Machine> machines = machineRepository.findByOwner(owner);
        return ResponseEntity.ok(machines);
    }

    @Transactional
    public Void deleteMachine(Machine machine, String token) {
        AuthToken authToken = tokenRepository.findByToken(token.substring(7))
                .orElseThrow(() -> new RuntimeException("Token inválido"));
        User owner = authToken.getUser();
        String name = machine.getName();
        this.machineRepository.deleteMachineByOwnerAndName(owner, name);
        return null;
    }

    @Transactional
    public ResponseEntity<Object> updateMachine(String token, UpdateMachineRequest request) {
        AuthToken authToken = tokenRepository.findByToken(token.substring(7))
                .orElseThrow(() -> new RuntimeException("Token inválido"));
        User owner = authToken.getUser();
        Machine machine = machineRepository
                .findByOwnerAndName(owner, request.machine_name())
                .orElseThrow(() ->
                        new RuntimeException("Máquina não encontrada para este usuário")
                );

        machine.setName(request.name());
        machine.setType(request.type());

        return ResponseEntity.ok(machine);
    }
}
