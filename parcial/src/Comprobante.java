
import java.time.LocalDateTime;
import java.util.UUID;

public class Comprobante {

    private String idTx;
    private String tipoOperacion;
    private LocalDateTime fecha;
    private String sucursal;
    private double valorRetiro;
    private double saldo;

    public Comprobante(String tipo, LocalDateTime fecha, double valor, double saldo, String sucursal){

        this.idTx = UUID.randomUUID().toString();
        this.tipoOperacion = tipo;
        this.fecha = fecha;
        this.valorRetiro = valor;
        this.saldo = saldo;
        this.sucursal = sucursal;

    }

    public void imprimir(){

        System.out.println("\n------ COMPROBANTE ------");
        System.out.println("TX: "+idTx);
        System.out.println("Operacion: "+tipoOperacion);
        System.out.println("Fecha: "+fecha);
        System.out.println("Sucursal/Cajero: "+sucursal);
        System.out.println("Valor retiro: "+valorRetiro);
        System.out.println("Saldo restante: "+saldo);
        System.out.println("-------------------------");

    }
}
