package TechZone;

class Reporte {
    double totalVentas;

    public Reporte(double totalVentas) {
        this.totalVentas = totalVentas;
    }

    void mostrarReporte() {
        System.out.println("=== REPORTE ===");
        System.out.println("Total de la venta: " + totalVentas);
    }
}