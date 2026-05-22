
package navessimulacro;


public class CruceroEstelar extends Nave{
    int cantidadPasajeros;
    
    public CruceroEstelar(String nombre, int capacidadTripulacion, int anioLanzamiento, int cantidadPasajeros){
        this.nombre = nombre;
        this.capacidadTripulacion = capacidadTripulacion;
        this.anioLanzamiento = anioLanzamiento;
        this.cantidadPasajeros = cantidadPasajeros;
    }
    
    @Override
    public Nave clonar() { // la clase sabe clonarse
        return new CruceroEstelar(nombre, capacidadTripulacion, anioLanzamiento, cantidadPasajeros);
    }
    
    @Override
    public String mostrarNave(){
        return super.mostrarNave() + "PASAJEROS: "+cantidadPasajeros;
    }
}
