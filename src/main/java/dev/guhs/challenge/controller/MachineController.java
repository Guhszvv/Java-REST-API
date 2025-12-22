package dev.guhs.challenge.controller;

import dev.guhs.challenge.dto.UpdateMachineRequest;
import dev.guhs.challenge.model.AuthToken;
import dev.guhs.challenge.model.Machine;
import dev.guhs.challenge.service.MachineService;
import jakarta.annotation.security.PermitAll;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@PermitAll
@RestController
@RequestMapping("/machines")
public class MachineController {
    private final MachineService machineService;

    public MachineController(MachineService machineService) {
        this.machineService = machineService;
    }

    @PostMapping("/register")
    public ResponseEntity<Object> createMachine(@RequestBody Machine machine, @RequestHeader("Authorization") String token) {
        return machineService.registerMachine(machine, token);
    }

    @PostMapping("/list")
    public ResponseEntity<Object> listMachines(@RequestHeader("Authorization") String token) {
        return machineService.listMachines(token);
    }

    @DeleteMapping()
    public Void deleteMachine(@RequestBody Machine machine, @RequestHeader("Authorization") String token) {
        return machineService.deleteMachine(machine, token);
    }

    @PostMapping("/update")
    public ResponseEntity<Object> updateMachine(
            @RequestBody UpdateMachineRequest request,
            @RequestHeader("Authorization") String token) {
        return machineService.updateMachine(token, request);
    }
}
