package entidad;

public class Cliente {
    private String id;
    private String nombre;
    private String email;
    private String telefono;
    private boolean esUrgente;

    public Cliente(String id, String nombre, String email, String telefono, boolean esUrgente) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.esUrgente = esUrgente;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean esUrgente() {
        return esUrgente;
    }

    @Override
    public String toString() {
        String tipo = esUrgente ? "URGENTE" : "NORMAL";
        return String.format("[%s] %s (%s)", id, nombre, tipo);
    }
}