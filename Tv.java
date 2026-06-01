/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tv;
//Kelvin Garcia Vargas 20241606
public class Tv {    
        private String marca;
        private int pulgadas;
        private boolean encendido;
        private int volumen;
        
        // ============= Getters y Setters ==========
        public String getMarca(){
            return marca;
        }
        
        public void setMarca(String marca) {
        this.marca = marca;
        }

        public int getPulgadas() {
        return pulgadas;
        }

        public void setPulgadas(int pulgadas) {
        this.pulgadas = pulgadas;
        }

        public boolean isEncendido() {
        return encendido;
        }

        public void setEncendido(boolean encendido) {
        this.encendido = encendido;
        }

        public int getVolumen() {
        return volumen;
        }

        public void setVolumen(int volumen) {
        this.volumen = volumen;
        }
    
        // ====== Metodos ========
        public void encender() {
        System.out.println("La Tv se esta encendiendo.");
        encendido = true;
        }

        public void apagar() {
        System.out.println("La Tv se esta apagando.");
        encendido = false;
        }

        public void subirVolumen() {
        System.out.println("Subiendo el volumen.");
        volumen++;
        }

        public void bajarVolumen() {
        System.out.println("Bajando el volumen.");
        volumen--;
        }
}
        

    

