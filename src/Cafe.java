public class Cafe {

    private String nombre;
    private String tamano;
    private double precio;
    private String nombreCliente;

    public Cafe(String nombre, String tamano, double precio,  String nombreCliente) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;
        this.nombreCliente = nombreCliente;
    }

    public Cafe() {}

    public String getNombreCliente(){
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente){
        this.nombreCliente = nombreCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void mostrarTicket() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Tamano: " + tamano);
        System.out.println("Precio: " + precio);
    }

}