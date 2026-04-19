/**
 * @author Ivana Paredes
 * @since 04/2026
 */

public class Main {
    public void main(String[] args) {
        CentroControl centroControl = new CentroControl();

        Vehiculo dron = new DronTransporte("D1");
        Vehiculo camion = new CamionAutonomo("C1");

        centroControl.registrarUnidad(dron);
        centroControl.registrarUnidad(camion);

        centroControl.monitorearFlota();
    }
}