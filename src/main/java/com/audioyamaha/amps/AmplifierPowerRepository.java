package com.audioyamaha.amps;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AmplifierPowerRepository extends JpaRepository<AmplifierPower, Long> {

    List<AmplifierPower>findByAmplifierId(Long amplifierId);
}
