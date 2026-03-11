package com.audioyamaha.amps.controller;

import com.audioyamaha.amps.Amplifier;
import com.audioyamaha.amps.service.AmplifierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/amplifiers")
@CrossOrigin
public class AmplifierController {

    @Autowired
    private AmplifierService amplifierService;

    @GetMapping
    public List<Amplifier> getAmplifiers(){
        return amplifierService.getAllAmplifiers();
    }
}
