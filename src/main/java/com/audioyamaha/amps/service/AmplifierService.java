package com.audioyamaha.amps.service;

import com.audioyamaha.amps.Amplifier;
import com.audioyamaha.amps.AmplifierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AmplifierService {

    @Autowired
    private AmplifierRepository amplifierRepository;

    public List<Amplifier> getAllAmplifiers(){
        return amplifierRepository.findAll();
    }
}
