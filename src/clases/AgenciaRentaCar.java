package clases;

/**
 *
 * @author jonat
 */
public class AgenciaRentaCar {
    private Auto listaAutos[];
    private int numRegs;

    public AgenciaRentaCar(int tam) {
        this.listaAutos = new Auto[tam];
        
        for (int i = 0; i < listaAutos.length; i++) {
            this.listaAutos[i]= new Auto();
        }
        
        this.numRegs = 0;
    }

    public Auto[] getListaAutos() {
        return listaAutos;
    }

    public void setListaAutos(Auto[] listaAutos) {
        this.listaAutos = listaAutos;
    }

    public int getNumRegs() {
        return numRegs;
    }

    public void setNumRegs(int numRegs) {
        this.numRegs = numRegs;
    }
        
    public void agregarAuto(Auto auto){
        listaAutos[numRegs] = auto;
        
        numRegs ++;
    }
        
    public void alquilarAuto(String placa){
        
    }
    public void devolverAuto(String placa){
        
    }
    
    public void mostrarCatalogo(){
        
    }
}
