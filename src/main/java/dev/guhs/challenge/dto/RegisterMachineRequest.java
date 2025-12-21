package dev.guhs.challenge.dto;

import dev.guhs.challenge.model.Machine;

public record RegisterMachineRequest(
        String name,
        Machine.EquipmentType type
) {}
