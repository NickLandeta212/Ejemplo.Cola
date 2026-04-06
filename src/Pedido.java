import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pedido {
    private String codigo;
    private String descripcion;
    private LocalDateTime fecha;
    private int cantidad;

    public Pedido(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getFecha() {

        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyy HH:mm:ss"));

    }

    @Override
    public String toString() {
        return "Pedido" +
                "Código:'" + codigo +
                ", descripcion'" + descripcion +
                ", fecha:" + fecha +
                ", nPlato:" + cantidad;
    }
}
