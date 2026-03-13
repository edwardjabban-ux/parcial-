
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== BIENVENIDO AL CAJERO UNIBANKSALUD =====");

        System.out.println("Seleccione tipo de cuenta:");
        System.out.println("1. Ahorros");
        System.out.println("2. Corriente");
        System.out.println("0. Cancelar");

        int tipo = sc.nextInt();
        sc.nextLine();

        if(tipo == 0){
            System.out.println("Operacion cancelada.");
            return;
        }

        String tipoCuenta = (tipo == 1) ? "Ahorros" : "Corriente";

        System.out.print("Ingrese su clave de 4 digitos: ");
        String clave = sc.nextLine();

        Cliente cliente = new Cliente("Edward","123456",clave,tipoCuenta);

        Cajero cajero = new Cajero("ATM-01","Sucursal Centro");

        cajero.iniciar(cliente);
    }
}
