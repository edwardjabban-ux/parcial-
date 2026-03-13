
public class Cliente {

    private String nombre;
    private String documento;
    private Seguridad seguridad;
    private Cuenta cuenta;

    public Cliente(String nombre, String documento, String clave, String tipoCuenta){

        this.nombre = nombre;
        this.documento = documento;
        this.seguridad = new Seguridad(clave);
        this.cuenta = new Cuenta("001",435000,tipoCuenta);
    }

    public boolean validarClave(String clave){
        return seguridad.validarClave(clave);
    }

    public void cambiarClave(String nuevaClave){
        seguridad.setClave(nuevaClave);
    }

    public Cuenta getCuenta(){
        return cuenta;
    }
}
