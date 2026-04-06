import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cafe cafe = new Cafe();

        System.out.println("Nombre cliente: ");
        cafe.setNombreCliente(sc.next());

        System.out.print("Ingrese el nombre del cafe: ");
        cafe.setNombre(sc.next());

        System.out.print("Ingrese el valor del cafe: " );
        cafe.setPrecio(sc.nextDouble());

        System.out.print("Ingrese el tamaño del cafe: " );
        cafe.setTamano(sc.next());

        System.out.println("");

        System.out.println("Ticket de: "+cafe.getNombreCliente());

        cafe.mostrarTicket();

    }

}