public class TarjetaPersonalizada extends Tarjeta {

    public TarjetaPersonalizada(String numero) {
        super(numero);
    }

    @Override
    public void pagarViaje(double tarifa) {
        double descuento = tarifa * 0.1;
        double tarifaFinal = tarifa - descuento;
        System.out.println("Descuento aplicado: " + descuento);
        super.pagarViaje(tarifaFinal);
    }
}