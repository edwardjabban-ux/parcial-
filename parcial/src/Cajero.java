
import java.util.Scanner;

public class Cajero {

    private String idCajero;
    private String ubicacion;
    private int retirosHoy;

    public Cajero(String id, String ubicacion){
        this.idCajero = id;
        this.ubicacion = ubicacion;
        this.retirosHoy = 0;
    }

    public void iniciar(Cliente cliente){

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese clave: ");
        String clave = sc.nextLine();

        if(!cliente.validarClave(clave)){
            System.out.println("Clave incorrecta");
            return;
        }

        int opcion;

        do{

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Cambiar clave");
            System.out.println("0. Salir");

            opcion = sc.nextInt();

            switch(opcion){

                case 1:
                    System.out.println("Saldo actual: "+cliente.getCuenta().consultarSaldo());
                break;

                case 2:
                    realizarRetiro(cliente, sc);
                break;

                case 3:
                    cambiarClave(cliente, sc);
                break;

            }

        }while(opcion != 0);

        System.out.println("Gracias por usar el cajero.");
    }

    private void realizarRetiro(Cliente cliente, Scanner sc){

        System.out.println("Ingrese monto a retirar (0 cancelar): ");
        double monto = sc.nextDouble();

        if(monto == 0){
            System.out.println("Operacion cancelada");
            return;
        }

        if(!validarRetiro(monto,cliente)){
            return;
        }

        System.out.println("Confirmar retiro? 1=Si 0=Cancelar");
        int confirm = sc.nextInt();

        if(confirm == 0){
            System.out.println("Retiro cancelado");
            return;
        }

        cliente.getCuenta().retirar(monto);
        retirosHoy++;

        Operacion op = new Operacion("Retiro",monto);
        op.generarComprobante(cliente.getCuenta().consultarSaldo(), ubicacion);

    }

    private void cambiarClave(Cliente cliente, Scanner sc){

        sc.nextLine();
        System.out.println("Ingrese nueva clave:");
        String nueva = sc.nextLine();

        if(nueva.length() != 4){
            System.out.println("La clave debe tener 4 digitos");
            return;
        }

        cliente.cambiarClave(nueva);

        System.out.println("Clave cambiada correctamente.");
    }

    public boolean validarRetiro(double monto,Cliente cliente){

        if(monto < 20000){
            System.out.println("Retiro minimo 20000");
            return false;
        }

        if(monto > 400000){
            System.out.println("Retiro maximo 400000");
            return false;
        }

        if(retirosHoy >= 3){
            System.out.println("Maximo 3 retiros por dia");
            return false;
        }

        if(monto > cliente.getCuenta().consultarSaldo()){
            System.out.println("Saldo insuficiente");
            return false;
        }

        return true;
    }
}
