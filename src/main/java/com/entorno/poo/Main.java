package com.entorno.poo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // CASA
        Casa casa1 = new Casa(); // Constructor vacío
        Casa casa2 = new Casa(
                "Calle 123 #45-67",
                3,
                true,
                BigDecimal.valueOf(250000),
                LocalDate.of(2015, 6, 10),
                Arrays.asList("Ana", "Luis", "Carlos")
        );

        // TRABAJO
        Trabajo trabajo1 = new Trabajo(); // Constructor vacío
        Trabajo trabajo2 = new Trabajo(
                "TechCorp",
                "Desarrollador Backend",
                BigDecimal.valueOf(4500000),
                40,
                true,
                LocalDate.of(2022, 3, 1)
        );

        // UNIVERSIDAD
        Universidad universidad1 = new Universidad(); // Constructor vacío
        Universidad universidad2 = new Universidad(
                "Universidad Nacional",
                "Medellín",
                12,
                true,
                BigDecimal.valueOf(800000000),
                LocalDate.of(1954, 9, 15)
        );

        // Impresión de objetos
        System.out.println("=== CASAS ===");
        System.out.println(casa1);
        System.out.println(casa2);

        System.out.println("\n=== TRABAJOS ===");
        System.out.println(trabajo1);
        System.out.println(trabajo2);

        System.out.println("\n=== UNIVERSIDADES ===");
        System.out.println(universidad1);
        System.out.println(universidad2);
    }
}
