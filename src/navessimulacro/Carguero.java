
package navessimulacro;

public class Carguero extends Nave{
    int capacidadCarga;
    
    public static int devuelveCarga(int carga){
        if(carga > 500){
            return 500;
        }
        else if(carga < 100){
            return 100; 
        }
        else{
            return carga;
        }
    }
    
    public Carguero(String nombre, int capacidadTripulacion, int anioLanzamiento, int capacidadCarga){
        this.nombre = nombre;
        this.capacidadTripulacion = capacidadTripulacion;
        this.anioLanzamiento = anioLanzamiento;
        
        this.capacidadCarga = devuelveCarga(capacidadCarga);
    }
    
    @Override
    public String mostrarNave(){
        return super.mostrarNave() + "CAPACIDAD CARGA: "+capacidadCarga;
    }
    
    @Override
    public Nave clonar() { // la clase sabe clonarse
        return new Carguero(nombre, capacidadTripulacion, anioLanzamiento, capacidadCarga);
    }
}
