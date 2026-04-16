package TechZone;

class Cliente {
    String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    void mostrarCliente() {
        System.out.println("Cliente: " + nombre);
    }
}
