
public class Cuenta {

    private String numeroCuenta;
    private double saldo;
    private String tipoCuenta;

    public Cuenta(String numeroCuenta, double saldo, String tipoCuenta){
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.tipoCuenta = tipoCuenta;
    }

    public boolean retirar(double monto){

        if(monto <= saldo){
            saldo -= monto;
            return true;
        }
        return false;
    }

    public double consultarSaldo(){
        return saldo;
    }
}
