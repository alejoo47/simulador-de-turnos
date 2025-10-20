package controlador;

import entidad.Cliente;
import modelo.SimuladorModelo;
import vista.SimuladorVista;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class SimuladorControlador {
    private final SimuladorModelo modelo;
    private final SimuladorVista vista;
    
    public SimuladorControlador(SimuladorModelo modelo, SimuladorVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void manejarCapturarDatos(JFrame frameCaptura, boolean esUrgente) {
        String[] datos = vista.getDatosCaptura();
        
        if (datos == null || datos[0].isEmpty() || datos[1].isEmpty()) {
            vista.setCapturaStatus("Error: ID y Nombre son obligatorios.", Color.RED);
            return;
        }
        
        Cliente nuevoCliente = new Cliente(datos[0], datos[1], datos[2], datos[3], esUrgente);
        modelo.agregarCliente(nuevoCliente);
        
        vista.setCapturaStatus("Cliente " + (esUrgente ? "URGENTE" : "NORMAL") + " registrado.", Color.BLUE);
        
        actualizarVista();
    }
    
    public void manejarAtender() {
        Cliente atendido = modelo.atenderSiguiente();
        if (atendido == null) {
            vista.mostrarMensaje("No hay clientes en espera (cola o pila).");
        }
        actualizarVista();
    }
    
    public void manejarRegistrar() {
        boolean movido = modelo.moverNormalAUrgente();
        
        if (movido) {
            vista.mostrarMensaje("Cliente movido de COLA a PILA URGENTE.");
        } else {
            vista.mostrarMensaje("La COLA NORMAL está vacía. No se puede mover ningún cliente.");
        }
        actualizarVista();
    }
    
    public void manejarMoverUltimoFrente() {
        modelo.moverUltimoFrente();
        actualizarVista();
    }
    
    public void manejarLimpiar() {
        modelo.limpiar();
        actualizarVista();
    }
    
    public void actualizarVista() {
        vista.actualizar(modelo);
    }
}