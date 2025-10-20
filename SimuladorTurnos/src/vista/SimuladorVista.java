package vista;

import controlador.SimuladorControlador;
import modelo.SimuladorModelo;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class SimuladorVista extends JFrame {

    public SimuladorControlador controlador; 
    
    private JLabel lblAtendiendoAhora;
    private JLabel lblUrgentes;
    private JLabel lblCola;
    private JLabel lblMaxCola;
    private JLabel lblMaxPila;
    private JTextArea txtCola;
    private JTextArea txtPila;
    private JTextArea txtHistorial;

    private JTextField txtId, txtNombre, txtEmail, txtTelefono;
    private JLabel lblCapturaStatus;

    public SimuladorVista(SimuladorControlador controlador) {
        this.controlador = controlador;
        
        setTitle("Simulador de Turnos (LinkedList) - MVC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        inicializarComponentes();
        
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout());

        JPanel pnlNorte = new JPanel(new BorderLayout());
        pnlNorte.add(crearBarraControles(), BorderLayout.NORTH);
        
        lblAtendiendoAhora = new JLabel("Atendiendo ahora: (sin atención en curso)");
        lblAtendiendoAhora.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblAtendiendoAhora.setForeground(Color.BLUE);
        pnlNorte.add(lblAtendiendoAhora, BorderLayout.SOUTH);
        add(pnlNorte, BorderLayout.NORTH);

        JPanel pnlCentro = new JPanel(new GridLayout(1, 2, 10, 0));
        
        txtCola = crearAreaTextoEstado("COLA (head → tail)");
        txtPila = crearAreaTextoEstado("PILA (top → ...)");
        
        pnlCentro.add(new JScrollPane(txtCola));
        pnlCentro.add(new JScrollPane(txtPila));
        add(pnlCentro, BorderLayout.CENTER);

        JPanel pnlSur = new JPanel(new GridLayout(1, 2, 10, 0));
        pnlSur.add(crearPanelMetricas());
        pnlSur.add(crearPanelHistorial());
        add(pnlSur, BorderLayout.SOUTH);
    }
    
    private JPanel crearBarraControles() {
        JPanel pnlControles = new JPanel();
        
        JButton btnCapturar = new JButton("Capturar datos");
        JButton btnRegistrar = new JButton("Reclasificar (N->U)"); 
        JButton btnAtender = new JButton("Atender");
        JButton btnMover = new JButton("Mover Último->Frente");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnSalir = new JButton("Salir");
        
        pnlControles.add(btnCapturar);
        pnlControles.add(btnRegistrar);
        pnlControles.add(btnAtender);
        pnlControles.add(btnMover);
        pnlControles.add(btnLimpiar);
        pnlControles.add(btnSalir);

        btnCapturar.addActionListener(e -> mostrarVentanaCaptura());
        btnRegistrar.addActionListener(e -> controlador.manejarRegistrar());
        btnAtender.addActionListener(e -> controlador.manejarAtender());
        btnMover.addActionListener(e -> controlador.manejarMoverUltimoFrente());
        btnLimpiar.addActionListener(e -> controlador.manejarLimpiar());
        btnSalir.addActionListener(e -> System.exit(0));

        return pnlControles;
    }
    
    private JTextArea crearAreaTextoEstado(String titulo) {
        JTextArea textArea = new JTextArea("[Vacia]");
        textArea.setEditable(false);
        textArea.setBorder(javax.swing.BorderFactory.createTitledBorder(titulo));
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        return textArea;
    }

    private JPanel crearPanelMetricas() {
        JPanel pnlMetricas = new JPanel(new GridLayout(4, 2));
        pnlMetricas.setBorder(javax.swing.BorderFactory.createTitledBorder("Métricas en vivo"));

        lblUrgentes = new JLabel("Urgentes: 0 | Cola: 0");
        lblCola = new JLabel("Total Atendidos: 0");
        lblMaxCola = new JLabel("Máx COLA: 0");
        lblMaxPila = new JLabel("Máx PILA: 0");

        pnlMetricas.add(new JLabel("Urgentes / Normal:"));
        pnlMetricas.add(lblUrgentes);
        pnlMetricas.add(new JLabel("Atendidos (Normal/Urgente):"));
        pnlMetricas.add(lblCola);
        pnlMetricas.add(new JLabel("Máx COLA:"));
        pnlMetricas.add(lblMaxCola);
        pnlMetricas.add(new JLabel("Máx PILA:"));
        pnlMetricas.add(lblMaxPila);
        
        return pnlMetricas;
    }
    
    private JPanel crearPanelHistorial() {
        JPanel pnlHistorial = new JPanel(new BorderLayout());
        pnlHistorial.setBorder(javax.swing.BorderFactory.createTitledBorder("Historial de atenciones (en vivo)"));
        
        JLabel header = new JLabel("Fecha/Hora | Tipo | Cliente");
        header.setFont(new Font("Monospaced", Font.BOLD, 10));
        header.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        
        txtHistorial = new JTextArea();
        txtHistorial.setEditable(false);
        txtHistorial.setFont(new Font("Monospaced", Font.PLAIN, 10));
        
        pnlHistorial.add(header, BorderLayout.NORTH);
        pnlHistorial.add(new JScrollPane(txtHistorial), BorderLayout.CENTER);
        
        return pnlHistorial;
    }

    private void mostrarVentanaCaptura() {
        JFrame frameCaptura = new JFrame("Captura de Datos de Cliente");
        frameCaptura.setSize(350, 300);
        frameCaptura.setLocationRelativeTo(this);
        frameCaptura.setLayout(new GridLayout(7, 2, 5, 5));
        
        txtId = new JTextField();
        txtNombre = new JTextField();
        txtEmail = new JTextField();
        txtTelefono = new JTextField();
        
        JButton btnNormal = new JButton("Registrar Normal");
        JButton btnUrgente = new JButton("Registrar Urgente");
        
        lblCapturaStatus = new JLabel("Llene los campos para registrar", SwingConstants.CENTER);
        lblCapturaStatus.setForeground(Color.GRAY);

        frameCaptura.add(new JLabel("ID:"));
        frameCaptura.add(txtId);
        frameCaptura.add(new JLabel("Nombre:"));
        frameCaptura.add(txtNombre);
        frameCaptura.add(new JLabel("Email:"));
        frameCaptura.add(txtEmail);
        frameCaptura.add(new JLabel("Teléfono:"));
        frameCaptura.add(txtTelefono);
        
        frameCaptura.add(btnNormal);
        frameCaptura.add(btnUrgente);
        
        frameCaptura.add(new JLabel("Estado:"));
        frameCaptura.add(lblCapturaStatus);

        btnNormal.addActionListener(e -> controlador.manejarCapturarDatos(frameCaptura, false));
        btnUrgente.addActionListener(e -> controlador.manejarCapturarDatos(frameCaptura, true));
        
        frameCaptura.setVisible(true);
    }
    
    public void actualizar(SimuladorModelo modelo) {
        lblAtendiendoAhora.setText("Atendiendo ahora: " + modelo.getClienteEnAtencion());
        
        txtCola.setText(modelo.getEstadoCola());
        txtPila.setText(modelo.getEstadoPila());
        txtHistorial.setText(modelo.getHistorialAtenciones());

        lblUrgentes.setText(String.format("Urgentes: %d | Cola: %d", 
                                          modelo.getTamanoPila(), 
                                          modelo.getTamanoCola()));
        
        lblCola.setText(String.format("Normal=%d, Urgente=%d", 
                                          modelo.getAtendidosNormal(), 
                                          modelo.getAtendidosUrgentes()));
        
        lblMaxCola.setText("Máx COLA: " + modelo.getMaxCola());
        lblMaxPila.setText("Máx PILA: " + modelo.getMaxPila());
    }

    public String[] getDatosCaptura() {
        if (txtId == null) return null;
        
        return new String[]{
            txtId.getText(), 
            txtNombre.getText(), 
            txtEmail.getText(), 
            txtTelefono.getText()
        };
    }
    
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
    
    public void setCapturaStatus(String mensaje, Color color) {
        lblCapturaStatus.setText(mensaje);
        lblCapturaStatus.setForeground(color);
    }
}