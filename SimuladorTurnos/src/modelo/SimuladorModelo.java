package modelo;

import entidad.Cliente;
import java.util.LinkedList;
import java.util.Optional;

public class SimuladorModelo {
    private final LinkedList<Cliente> colaTurnos = new LinkedList<>(); 
    private final LinkedList<Cliente> pilaUrgentes = new LinkedList<>(); 

    private Optional<Cliente> clienteEnAtencion = Optional.empty();
    private int atendidosNormal = 0;
    private int atendidosUrgentes = 0;
    private int maxCola = 0;
    private int maxPila = 0;
    private final LinkedList<String> historialAtenciones = new LinkedList<>();

    public void agregarCliente(Cliente cliente) {
        if (cliente.esUrgente()) {
            pilaUrgentes.push(cliente);
        } else {
            colaTurnos.offer(cliente);
        }
        actualizarMáximos();
    }

    public Cliente atenderSiguiente() {
        Cliente clienteAtendido = null;

        if (!pilaUrgentes.isEmpty()) {
            clienteAtendido = pilaUrgentes.pop();
            atendidosUrgentes++;
            historialAtenciones.addFirst(formatearRegistro(clienteAtendido, "Urgente"));
        } 
        else if (!colaTurnos.isEmpty()) {
            clienteAtendido = colaTurnos.poll();
            atendidosNormal++;
            historialAtenciones.addFirst(formatearRegistro(clienteAtendido, "Normal"));
        }
        
        this.clienteEnAtencion = Optional.ofNullable(clienteAtendido);
        return clienteAtendido;
    }

    public void moverUltimoFrente() {
        if (!colaTurnos.isEmpty()) {
            Cliente ultimo = colaTurnos.pollLast(); 
            if (ultimo != null) {
                colaTurnos.addFirst(ultimo); 
            }
        }
    }
    
    public boolean moverNormalAUrgente() {
        Cliente clienteAMover = colaTurnos.poll(); 
        
        if (clienteAMover != null) {
            pilaUrgentes.push(clienteAMover);
            actualizarMáximos();
            return true;
        }
        return false;
    }

    public void limpiar() {
        colaTurnos.clear();
        pilaUrgentes.clear();
        historialAtenciones.clear();
        clienteEnAtencion = Optional.empty();
        atendidosNormal = 0;
        atendidosUrgentes = 0;
        maxCola = 0;
        maxPila = 0;
    }

    private void actualizarMáximos() {
        maxCola = Math.max(maxCola, colaTurnos.size());
        maxPila = Math.max(maxPila, pilaUrgentes.size());
    }
    
    private String formatearRegistro(Cliente cliente, String tipo) {
        String hora = java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));
        return String.format("%s | %-10s | %s", hora, tipo, cliente.getNombre());
    }
    
    public String getEstadoCola() {
        if (colaTurnos.isEmpty()) return "[Vacia]";
        StringBuilder sb = new StringBuilder();
        for (Cliente c : colaTurnos) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }

    public String getEstadoPila() {
        if (pilaUrgentes.isEmpty()) return "[Vacia]";
        StringBuilder sb = new StringBuilder();
        for (Cliente c : pilaUrgentes) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }
    
    public String getClienteEnAtencion() {
        return clienteEnAtencion.map(Cliente::toString).orElse("(sin atención en curso)");
    }

    public int getTamanoCola() {
        return colaTurnos.size();
    }

    public int getTamanoPila() {
        return pilaUrgentes.size();
    }

    public int getMaxCola() {
        return maxCola;
    }

    public int getMaxPila() {
        return maxPila;
    }

    public int getAtendidosNormal() {
        return atendidosNormal;
    }

    public int getAtendidosUrgentes() {
        return atendidosUrgentes;
    }
    
    public String getHistorialAtenciones() {
        StringBuilder sb = new StringBuilder();
        int limite = Math.min(historialAtenciones.size(), 20); 
        for (int i = 0; i < limite; i++) {
            sb.append(historialAtenciones.get(i)).append("\n");
        }
        return sb.toString();
    }
}