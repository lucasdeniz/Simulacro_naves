
package navessimulacro;


public abstract class Nave implements Comparable<Nave>{
    protected String nombre;
    protected int capacidadTripulacion;
    protected int anioLanzamiento;
    
    
    public String mostrarNave(){
        return "NOMBRE: "+nombre+ " | CAPACIDAD TRIPULACION: "+capacidadTripulacion+ " | Anio Lanzamiento: "+anioLanzamiento+" | ";
    }

    @Override  
    public int compareTo(Nave n) { //para ordenar quien va antes, quien va despues, o si son iguales
        int resultado = this.nombre.compareTo(n.nombre); // devuelve positivo negativo o cero segun abecedario
        if(resultado != 0){
            return resultado;
        }
        return n.anioLanzamiento - this.anioLanzamiento; // si los nombres son iguales ordeno por cual es mas nuevo
        
    }
    
    public abstract Nave clonar(); // las hijas tienen que implementarlo
    
    @Override
    public boolean equals(Object o){
        if(this == o){ //tienen la misma direccion de memoria
            return true;
        }
        if(o == null || getClass() != o.getClass()){ // el objeto parametro es null o las clases de los objetos son distintas
            return false;
        }
        
        Nave n = (Nave)o; // casteo y creo una nave para usar sus atributos y comparar
        return this.nombre.equals(n.nombre) && this.anioLanzamiento == n.anioLanzamiento; // retorna boolean, compara nombre y anio
    }
}
