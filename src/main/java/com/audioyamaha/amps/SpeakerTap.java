package com.audioyamaha.amps;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "speaker_taps")
@Data
public class SpeakerTap {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lineType;
    private Double tapWatts;

    @ManyToOne
    @JoinColumn(name = "speaker_id")
    private Speaker speaker;
}
