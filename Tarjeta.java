public class Tarjeta {
    protected String numero;
    protected double saldo;
    protected boolean activa;

    public Tarjeta(String numero) {
        this.numero = numero;
        this.saldo = 0;
        this.activa = true;
    }

    public void recargar(double monto) {
        saldo += monto;
        System.out.println("Recarga exitosa. Saldo: " + saldo);
    }

    public void pagarViaje(double tarifa) {
        if (activa && saldo >= tarifa) {
            saldo -= tarifa;
            System.out.println("Pago realizado. Saldo restante: " + saldo);
        } else {
            System.out.println("No se pudo realizar el pago.");
        }
    }
}