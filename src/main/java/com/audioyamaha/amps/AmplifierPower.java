package com.audioyamaha.amps;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "amplifier_power")
@Data
public class AmplifierPower {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String mode;
    private Double impedanceOhm;
    private Double powerWatts;

    @ManyToOne
    @JoinColumn(name = "amplifier_id")
    private Amplifier amplifier;
}
