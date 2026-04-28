public class TarjetaSubsidio extends Tarjeta {

    public TarjetaSubsidio(String numero) {
        super(numero);
    }

    @Override
    public void pagarViaje(double tarifa) {
        double tarifaFinal = tarifa * 0.5;
        System.out.println("Tarifa subsidiada: " + tarifaFinal);
        super.pagarViaje(tarifaFinal);
    }
}