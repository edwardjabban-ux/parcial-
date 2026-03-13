
import java.time.LocalDateTime;

public class Operacion {

    private String tipoOperacion;
    private double monto;
    private LocalDateTime fecha;

    public Operacion(String tipo, double monto){
        this.tipoOperacion = tipo;
        this.monto = monto;
        this.fecha = LocalDateTime.now();
    }

    public void generarComprobante(double saldo,String sucursal){

        Comprobante c = new Comprobante(
                tipoOperacion,
                fecha,
                monto,
                saldo,
                sucursal
        );

        c.imprimir();
    }
}
