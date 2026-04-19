/**
 * Esta clase hereda de @link Vehiculo
 * y luego implementa
 *
 * @author Ivana Paredes
 * @since 04/2026
 */

public class DronTransporte extends Vehiculo implements IConectable{

    /**
     * Constructor de la clase
     * @param id : identificador de los vehiculos
     */

    public DronTransporte(String id){
        super(id);

    }
    @Override
    public void patronMovimiento(){
        System.out.println("El dron vuela en el aire" +  getId());
    }

    @Override
    public void sincrinizarGPS() {

        System.out.println("Dron sincronizado GPS");
    }
}




























