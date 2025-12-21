package dev.guhs.challenge.controller;

import dev.guhs.challenge.model.Machine;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/machines")
public class MachineController {
    @PostMapping("/register")
    public String createMachine(@RequestBody Machine machine) {
        return "register machine";
    }
}
