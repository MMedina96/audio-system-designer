package com.audioyamaha.amps;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AmplifierRepository extends JpaRepository<Amplifier, Long> {

}
