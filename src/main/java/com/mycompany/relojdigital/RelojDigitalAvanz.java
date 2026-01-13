package com.mycompany.relojdigital;

import java.util.ArrayList;
import java.util.Scanner;

public class RelojDigitalAvanz {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      
        // int[] reloj = {0, 0};   // reloj[0] = hora, reloj[1] = minuto

       
        ArrayList<Integer> reloj = new ArrayList<>();
        reloj.add(0); // posición 0 = hora
        reloj.add(0); // posición 1 = minuto

        int opcion;

        do {
            System.out.println("\n--- MENÚ RELOJ DIGITAL ---");
            System.out.println("1. Mostrar hora");
            System.out.println("2. Adelantar una hora");
            System.out.println("3. Retrasar una hora");
            System.out.println("4. Adelantar un minuto");
            System.out.println("5. Retrasar un minuto");
            System.out.println("6. Reiniciar reloj");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1 -> mostrar(reloj);

                case 2 -> {
                    // reloj[0] = (reloj[0] + 1) % 24;
                    reloj.set(0, (reloj.get(0) + 1) % 24);
                    mostrar(reloj);
                }

                case 3 -> {
                    // reloj[0] = (reloj[0] - 1 + 24) % 24;
                    reloj.set(0, (reloj.get(0) - 1 + 24) % 24);
                    mostrar(reloj);
                }

                case 4 -> {
                    // reloj[1]++;
                    reloj.set(1, reloj.get(1) + 1);

                    if (reloj.get(1) == 60) {
                        reloj.set(1, 0);
                        reloj.set(0, (reloj.get(0) + 1) % 24);
                    }
                    mostrar(reloj);
                }

                case 5 -> {
                    // reloj[1]--;
                    reloj.set(1, reloj.get(1) - 1);

                    if (reloj.get(1) < 0) {
                        reloj.set(1, 59);
                        reloj.set(0, (reloj.get(0) - 1 + 24) % 24);
                    }
                    mostrar(reloj);
                }

                case 6 -> {
                    // reloj[0] = 0; reloj[1] = 0;
                    reloj.set(0, 0);
                    reloj.set(1, 0);
                    System.out.println("Reloj reiniciado a 00:00");
                }

                case 7 -> System.out.println("Saliendo del programa...");

                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 7);

        sc.close();
    }

    // static void mostrar(int[] reloj) {
    //     System.out.printf("Hora actual: %02d:%02d%n", reloj[0], reloj[1]);
    // }
    
    static void mostrar(ArrayList<Integer> reloj) {
        System.out.printf("Hora actual: %02d:%02d%n", reloj.get(0), reloj.get(1));
    }
}
