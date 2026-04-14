package main.java.com.example;
public class BuqueCarga extends Transporte {
    private int cantidadContenedores;
    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }
    public int getCantidadContenedores() { return cantidadContenedores; }
    public void setCantidadContenedores(int c) { this.cantidadContenedores = c; }
    public void atracarEnPuerto() {
        System.out.println("Buque " + getIdTransporte() + " esta listo para descarga.");
    }
    public void mostrarDatos() {
        System.out.println("ID: " + getIdTransporte());
        System.out.println("Combustible: " + getCombustible());
        System.out.println("Capacidad de Carga: " + getCapacidadCarga());
        System.out.println("Contenedores: " + cantidadContenedores);
    }
}
