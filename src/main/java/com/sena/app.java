package com.sena;

import java.util.ArrayList;

public class app{
    public static void main(String[] args) {

        // 1) creamos objetos (INSTANCIAS)

        aprendiz aprendiz1 = new aprendiz("777947869", "Oscar Gallego", "OsGal@gmail.com", 25);
        aprendiz aprendiz2 = new aprendiz("909644321", "María Torres", "MarTrr@gmail.com", 22);
        aprendiz aprendiz3 = new aprendiz("173789193", "Max Verstapen", "MaxVS@gmail.com", 28);

        // 2) guardamos los objetos en una lista

        ArrayList<aprendiz> ficha = new ArrayList<>();
        ficha.add(aprendiz1);
        ficha.add(aprendiz2);
        ficha.add(aprendiz3);


        for (aprendiz aprendiz : ficha) {
            aprendiz.mostrarInfo();
            System.out.println("----------------");
        }

        aprendiz1.setCorreo("OsGal@outlook.com");

        System.out.println("Información actualizada:");
        aprendiz1.mostrarInfo();

    }
}
