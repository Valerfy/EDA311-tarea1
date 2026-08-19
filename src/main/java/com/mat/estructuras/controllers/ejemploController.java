package com.mat.estructuras.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ejemploController {

    @GetMapping("/")
    public String hola() {
        return "hola hija";
    }
}