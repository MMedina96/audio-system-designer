package com.audioyamaha.amps;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "speakers")
@Data
public class Speaker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String modelName;
    private String speakerType;
    private Double nominalImpedance;
    private Double powerRmsWatts;
    private Double sensitivityDb;
    private Double maxSplDb;
    private Integer coverageHorizontal;
    private Integer coverageVertical;
    private Boolean hasTransformer;
}
