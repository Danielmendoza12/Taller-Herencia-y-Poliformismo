public class Main {
    public static void main(String[] args) {

        Tarjeta t1 = new TarjetaGenerica("001");
        Tarjeta t2 = new TarjetaPersonalizada("002");
        Tarjeta t3 = new TarjetaSubsidio("003");

    
        t1.recargar(5000);
        t2.recargar(5000);
        t3.recargar(5000);

        System.out.println("\n--- Pago de viaje ---");

        
        t1.pagarViaje(3000);
        t2.pagarViaje(3000);
        t3.pagarViaje(3000);
    }
}