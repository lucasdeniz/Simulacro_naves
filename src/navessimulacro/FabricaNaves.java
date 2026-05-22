
package navessimulacro;

import java.util.Scanner;

public class FabricaNaves {
    private static Scanner entrada = new Scanner(System.in); // siempre se usa la misma instancia porque es static
    
    public static Nave CrearNave(){
        int opcion;
        String nombreNave;
        int capacidadTripulacion;
        int anio;
        TipoMision mision;
        int cantidadPasajeros;
        int capacidadCarga;
        int indiceMision;     
        
        do{
            System.out.println("=== Tipo de Nave ===");
            System.out.println("1. Nave de Exploracion");
            System.out.println("2. Carguero");
            System.out.println("3. Crucero Estelar");
            System.out.print("Seleccione una Nave : ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            if(opcion > 0 & opcion < 4){
                break;
            }
            System.out.println("\nTipo de Nave NO VALIDA\n");
        }
        while(true);
        
        System.out.println("*** Ingrese los datos de la nueva Nave ***");
        do{
            System.out.println("Nombre : ");
            nombreNave = entrada.nextLine();
            if(nombreNave != null && !nombreNave.isBlank()){
                break;
            }
            System.out.println("Nombre NO VALIDO.");
        }while(true);
        
        
        System.out.println("Capacidad tripulacion : ");
        capacidadTripulacion = entrada.nextInt();entrada.nextLine();
        
        do{
            System.out.println("Año de lanzamiento : ");
            anio = entrada.nextInt(); entrada.nextLine();
            if(anio <= 0){
                System.out.println("Anio NO VALIDO.");
            }
        }while(anio <= 0);
        
        
        
        
        if(opcion == 1){
            do{
                System.out.println("Tipo de Mision: ");
                System.out.println("1. CARTOGRAFIA");
                System.out.println("2. INVESTIGACION");
                System.out.println("3. CONTACTO");
                System.out.print("Elija una opcion: ");
                indiceMision = entrada.nextInt();
                entrada.nextLine();
            }while(indiceMision < 1 || indiceMision > 3);
                
            if(indiceMision == 1){
                Exploracion e = new Exploracion(nombreNave, capacidadTripulacion, anio, TipoMision.CARTOGRAFIA);
                return e;
            }
            else if(indiceMision == 2){
                Exploracion e = new Exploracion(nombreNave, capacidadTripulacion, anio, TipoMision.INVESTIGACION);
                return e;
            }
            else{
                Exploracion e = new Exploracion(nombreNave, capacidadTripulacion, anio, TipoMision.CONTACTO);
                return e;
            }
        }
        else if(opcion == 2){
            System.out.println("Capacidad de carga : ");
            capacidadCarga = entrada.nextInt(); entrada.nextLine();
            Carguero c = new Carguero(nombreNave, capacidadTripulacion, anio, capacidadCarga);
            return c;
        }
        else{
            System.out.println("Cantidad de pasajeros : ");
            cantidadPasajeros = entrada.nextInt(); entrada.nextLine();
            CruceroEstelar ce = new CruceroEstelar(nombreNave, capacidadTripulacion, anio, cantidadPasajeros);
            return ce;
        }
    }  
}
