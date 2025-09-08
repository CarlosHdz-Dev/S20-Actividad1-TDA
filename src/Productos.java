import java.util.Scanner;

class Productos {
    // Abstracción y Encapsulamiento
    private String nombre;
    private double precio;
    private int cantidad;
    private String categoria;



    // Constructor vacío
    public Productos() {
        this.nombre = "";
        this.precio = 0.0;
        this.cantidad = 0;
        this.categoria = "";
    }
    // Constructor con parámetros
    public Productos(String nombre, double precio, int cantidad, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }


    //Metodos SET y GET
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }



    // Método para crear producto solicitando datos al usuario
    public void crearProducto(Scanner sc) {
        System.out.print("\nIngrese nombre del producto: ");
        this.nombre = sc.nextLine();

        // Validar precio
        while (true) {
            System.out.print("Ingrese precio del producto: ");
            if (sc.hasNextDouble()) {
                this.precio = sc.nextDouble();
                break;
            } else {
                System.out.println("Por favor, ingrese un valor numérico válido para el precio.");
                sc.next(); // limpiar entrada inválida
            }
        }

        // Validar cantidad
        while (true) {
            System.out.print("Ingrese cantidad del producto: ");
            if (sc.hasNextInt()) {
                this.cantidad = sc.nextInt();
                break;
            } else {
                System.out.println("Por favor, ingrese un número entero válido para la cantidad.");
                sc.next(); // limpiar entrada inválida
            }
        }

        sc.nextLine(); // limpiar buffer
        System.out.print("Ingrese categoría del producto: ");
        this.categoria = sc.nextLine();
    }


    // Método para imprimir la información del producto
    public void imprimirProducto() {
        System.out.println("\n--- Datos del Producto ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Categoría: " + categoria);        
        System.out.println("------------------------");
    }
}
