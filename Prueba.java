/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tv;
//Kelvin Garcia Vargas 20241606
public class Prueba {

    public static void main(String[] args) {

        Tv tv1 = new Tv();
        Tv tv2 = new Tv();
        Tv tv3 = new Tv();

        tv1.setMarca("Samsung");
        tv1.setPulgadas(55);
        tv1.setEncendido(false);
        tv1.setVolumen(20);

        tv2.setMarca("Alienware");
        tv2.setPulgadas(43);
        tv2.setEncendido(false);
        tv2.setVolumen(15);

        tv3.setMarca("Asus");
        tv3.setPulgadas(65);
        tv3.setEncendido(false);
        tv3.setVolumen(25);

        System.out.println("=== TV 1 ===");
        System.out.println("Marca: " + tv1.getMarca());
        System.out.println("Pulgadas: " + tv1.getPulgadas());
        System.out.println("Volumen: " + tv1.getVolumen());
        tv1.encender();
        tv1.subirVolumen();
        tv1.bajarVolumen();
        tv1.apagar();

        System.out.println();
        System.out.println("=== TV 2 ===");
        System.out.println("Marca: " + tv2.getMarca());
        System.out.println("Pulgadas: " + tv2.getPulgadas());
        System.out.println("Volumen: " + tv2.getVolumen());
        tv2.encender();
        tv2.subirVolumen();
        tv2.bajarVolumen();
        tv2.apagar();

        System.out.println();
        System.out.println("=== TV 3 ===");
        System.out.println("Marca: " + tv3.getMarca());
        System.out.println("Pulgadas: " + tv3.getPulgadas());
        System.out.println("Volumen: " + tv3.getVolumen());
        tv3.encender();
        tv3.subirVolumen();
        tv3.bajarVolumen();
        tv3.apagar();
    }
}