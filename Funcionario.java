public class Funcionario {

    private String rut;
    private String nombre;
    private String hora;

    public Funcionario(String rut, String nombre, String hora) {
        this.rut = rut;
        this.nombre = nombre;
        this.hora = hora;
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public String getHora() {
        return hora;
    }
}