package TechZone;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Cliente
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();
        Cliente cliente = new Cliente(nombre);
        cliente.mostrarCliente();

        // Producto
        Producto producto = new Producto("Mouse", 20);
        producto.mostrarProducto();

        // Pedido
        Pedido pedido = new Pedido(cliente, producto);
        pedido.mostrarTotal();

        // Método de pago
        System.out.println("\nSeleccione método de pago:");
        System.out.println("1. Efectivo");
        System.out.println("2. Tarjeta");
        int opcion = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        Pago pago;

        if (opcion == 1) {
            System.out.print("Ingrese monto recibido: ");
            double monto = sc.nextDouble();
            pago = new PagoEfectivo(monto);
        } else {
            sc.nextLine(); // limpiar buffer
            System.out.print("Número de tarjeta: ");
            String numero = sc.nextLine();

            System.out.print("Titular: ");
            String titular = sc.nextLine();

            pago = new PagoTarjeta(numero, titular);
        }

        // Procesar pago
        pago.pagar(pedido.total);

        // Reporte
        Reporte reporte = new Reporte(pedido.total);
        reporte.mostrarReporte();

        sc.close();
    }
}