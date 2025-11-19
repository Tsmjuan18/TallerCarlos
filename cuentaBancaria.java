public class cuentaBancaria {
      // Atributos privados
    private String nCuenta;
    private String titularPersona;
    private double saldoPersona;

    // Constructor
    public cuentaBancaria(String nCuenta, String titularPersona, double saldoPersona) {
        this.nCuenta = nCuenta;
        this.titularPersona = titularPersona;
        this.saldoPersona = saldoPersona;
    }

    // Getters y Setters
    public String getNumeroCuenta() {
        return nCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.nCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titularPersona;
    }

    public void setTitular(String titular) {
        this.titularPersona = titular;
    }

    public double getSaldo() {
        return saldoPersona;
    }

    public void setSaldo(double saldo) {
        this.saldoPersona = saldo;
    }

    // Método depositar
    public void deposito(double monto) {
        if (monto > 0) {
            saldoPersona += monto;
        } else {
            System.out.println("El monto a depositar debe ser positivo.");
        }
    }

    
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser positivo.");
        } else if (monto > saldoPersona) {
            System.out.println("Fondos insuficientes para realizar la operación.");
        } else {
            saldoPersona -= monto;
        }
    }

    
    public void mostrarDatos() {
        System.out.println("Número de Cuenta: " + nCuenta);
        System.out.println("Titular: " + titularPersona);
        System.out.println("Saldo: $" + saldoPersona);
    }
}
