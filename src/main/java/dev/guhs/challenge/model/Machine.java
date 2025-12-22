package dev.guhs.challenge.model;

import jakarta.persistence.*;

@Entity
public class Machine {

    public enum EquipmentType {
        Bomba,
        Ventilador
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private EquipmentType type;
    @ManyToOne
    private User owner;

    public Machine(String name, EquipmentType type, User owner) {
        this.name = name;
        this.type = type;
        this.owner = owner;
    }

    public Machine() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EquipmentType getType() {
        return type;
    }

    public User getOwner() {
        return owner;
    }

    public void setType(EquipmentType type) {
        this.type = type;
    }
}
