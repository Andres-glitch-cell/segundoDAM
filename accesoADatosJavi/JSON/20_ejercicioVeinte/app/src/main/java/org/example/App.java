package org.example;

import java.io.File;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class App {
    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("app/src/main/resources/personas.json");

        try {
            List<Persona> personas = mapper.readValue(file, new TypeReference<List<Persona>>() {
            });

            for (Persona p : personas) {
                System.out.println("El id de la persona es " + p.getId());
                System.out.println("El email de la persona es " + p.getEmail());
                System.out.println("Esta activa/o? " + p.isActivo());
                System.out.println("-----------------------------");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
