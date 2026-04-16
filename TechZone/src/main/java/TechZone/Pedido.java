package TechZone;

class Pedido {
    Cliente cliente;
    Producto producto;
    double total;

    public Pedido(Cliente cliente, Producto producto) {
        this.cliente = cliente;
        this.producto = producto;
        this.total = producto.precio;
    }

    void mostrarTotal() {
        System.out.println("Total a pagar: " + total);
    }
}