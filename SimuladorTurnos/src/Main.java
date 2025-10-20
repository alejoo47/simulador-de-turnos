import vista.SimuladorVista;
import modelo.SimuladorModelo;
import controlador.SimuladorControlador;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            SimuladorModelo modelo = new SimuladorModelo();

            SimuladorVista vista = new SimuladorVista(null); 
            
            SimuladorControlador controlador = new SimuladorControlador(modelo, vista);
            
            vista.controlador = controlador; 
            
            vista.setVisible(true);
            controlador.actualizarVista();
        });
    }
}