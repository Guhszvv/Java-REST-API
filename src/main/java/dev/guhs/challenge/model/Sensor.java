package dev.guhs.challenge.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.annotations.IdGeneratorType;

@Entity
public class Sensor {

    public enum SensorName {
        TCAg,
        TCAs,
        HF
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String machine;
    private SensorName name;

    public Sensor(Long id, String machine, SensorName name) {
        this.id = id;
        this.machine = machine;
        this.name = name;
    }

    public Sensor() {}

    public Long getId() {
        return id;
    }

    public String getMachine() {
        return machine;
    }

    public void setMachine(String machine) {
        this.machine = machine;
    }

    public SensorName getName() {
        return name;
    }

    public void setName(SensorName name) {
        this.name = name;
    }
}
