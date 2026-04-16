package TechZone;

class PagoEfectivo implements Pago {
    double montoRecibido;

    public PagoEfectivo(double montoRecibido) {
        this.montoRecibido = montoRecibido;
    }

    public void pagar(double total) {
        System.out.println("Pago en efectivo: " + total);
        System.out.println("Recibido: " + montoRecibido);
        System.out.println("Cambio: " + (montoRecibido - total));
    }
}
