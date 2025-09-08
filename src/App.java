import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Productos> listaProductos = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n########## MENÚ PRINCIPAL ##########");
            System.out.println("1. Crear Producto");
            System.out.println("2. Imprimir Productos");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            System.out.println("######################################");

            switch (opcion) {
                case 1:
                    Productos p = new Productos();
                    p.crearProducto(sc);
                    listaProductos.add(p);
                    System.out.println("\n Producto creado con éxito.");
                    break;

                case 2:
                    if (listaProductos.isEmpty()) {
                        System.out.println("\n No hay productos registrados.");
                    } else {
                        System.out.println("\n Lista de Productos:");
                        for (Productos prod : listaProductos) {
                            prod.imprimirProducto();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("\nDigite una opción válida.");
                    
            }

        } while (opcion != 3);

        sc.close();
    }
}