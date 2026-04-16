package TechZone;

class PagoTarjeta implements Pago {
    String numeroTarjeta;
    String titular;

    public PagoTarjeta(String numeroTarjeta, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
    }

    public void pagar(double total) {
        System.out.println("Pago con tarjeta: " + total);
        System.out.println("Titular: " + titular);
        System.out.println("Tarjeta: " + numeroTarjeta);
    }
}