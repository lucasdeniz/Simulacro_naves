
package navessimulacro;


public class Exploracion extends Nave{
    TipoMision mision;
    
    public Exploracion(String nombre, int capacidadTripulacion, int anioLanzamiento, TipoMision mision){
        this.nombre = nombre;
        this.capacidadTripulacion = capacidadTripulacion;
        this.anioLanzamiento = anioLanzamiento;
        this.mision = mision;
    }
    
    @Override
    public String mostrarNave(){
        return super.mostrarNave() + "MISION: "+mision;
    }

    @Override
    public Nave clonar() { // la clase sabe clonarse
        return new Exploracion(nombre, capacidadTripulacion, anioLanzamiento, mision);
    }
}
