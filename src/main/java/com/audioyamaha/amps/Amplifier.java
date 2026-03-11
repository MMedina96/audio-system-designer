package com.audioyamaha.amps;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "amplifiers")
@Data
public class Amplifier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String modelName;
    private Integer channels;
    private Double minImpedanceOhm;
    private Boolean has70v;
    private Boolean has100v;
    private Double rackUnits;
}
