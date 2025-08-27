
package clases;

/**
 *
 * @author jonat
 */
public class Auto {
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private double precioPorDia;
    private boolean disponible;

    public Auto(String placa, String marca, String modelo, int anio, double precioPorDia) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precioPorDia = precioPorDia;
        this.disponible = true;
    }
    public Auto() {
        this.placa = "";
        this.marca = "";
        this.modelo = "";
        this.anio = 0;
        this.precioPorDia = 0;
        this.disponible = true;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getPrecioPorDia() {
        return precioPorDia;
    }

    public void setPrecioPorDia(double precioPorDia) {
        this.precioPorDia = precioPorDia;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    public void alquilar(){
        
    }
    
    public void devolver(){
        
    }
    
    public String monstrarDatos(){
        return "";
    }
}
