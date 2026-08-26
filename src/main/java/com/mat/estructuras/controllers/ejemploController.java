package com.mat.estructuras.controllers;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ejemploController {
    int[]edades = new int [6];

    @GetMapping("/hola")
    public String hola() {
        return "hola hija";
    }
    @GetMapping("/edades")//http://localhost:8080/api/v1/edades
    public int[] getEdades(){
        edades[1] = 19;
        edades[2] = 21;
        edades[3] = 51;
        edades[4] = 30;
        edades[5] = 18;
        return edades;
    }
    // Request param http://localhost:8080/api/edad?num=30
    // Path variable http://localhost:8080/api/edad/30
    @GetMapping ("/agregarEdad/{edadNueva}")//http://localhost:8080/api/v1/agregarEdad/77
    public int [] agreagarEda(@PathVariable int edadNueva){
        int[] edadesExtendido = new int[6];
        for(int i = 0 ; i < 5; i++){
            edadesExtendido[i] = edades[i];
        }
        edadesExtendido [5] = edadNueva;
        return edadesExtendido;
    }
}
