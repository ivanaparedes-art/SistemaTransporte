/**
 * Esta clase abstracta Vehiculo es una superclase que permitira la herencia
 * de distintos tipos devehiculos con distintas acciones
 *
 * @author Ivana Paredes
 * @since 04/2026
 */

abstract class Vehiculo {

    private String id;
    /*Constructor de la clase Vehiculo
        * @param id : identificador de los vehiculos
        */

    public Vehiculo(String id){
            this.id = id;
        }
        //Getter del identificador id

    public String getId() {
        return id;
    }
        /*Metodo abstracto que se puede sobreescribir en la clase heredada de esta clase
         */

    public abstract void patronMovimiento();

}
