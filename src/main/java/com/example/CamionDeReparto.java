package main.java.com.example;
public class CamionDeReparto extends Transporte {
    private boolean tieneRefrigeracion;
    public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }
    public boolean isTieneRefrigeracion() { return tieneRefrigeracion; }
    public void setTieneRefrigeracion(boolean t) { this.tieneRefrigeracion = t; }
    @Override
    public void viajar(int distancia) {
        if (tieneRefrigeracion) {
            setCombustible(getCombustible() - (distancia / 10.0 * 2));
        } else {
            super.viajar(distancia);
        }
    }
}
