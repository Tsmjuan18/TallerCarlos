public class main {
     public static void main(String[] args) {
        cuentaBancaria cuentaPersona = new cuentaBancaria("12345", "Juan Perez", 500.0);

        cuentaPersona.deposito(200);
        cuentaPersona.retirar(100);
        cuentaPersona.mostrarDatos();
    }
}
