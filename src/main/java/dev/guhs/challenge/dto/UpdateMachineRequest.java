package dev.guhs.challenge.dto;

import dev.guhs.challenge.model.Machine;

public record UpdateMachineRequest(
        String machine_name,
        String name,
        Machine.EquipmentType type
) {}
