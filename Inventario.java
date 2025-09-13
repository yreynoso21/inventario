import java.util.Scanner;

public class Inventario {
    private Producto[] productos = new Producto[100];
    private int contador = 0;

    public void agregarProducto(Scanner sc, Bitacora bitacora) {
        System.out.print("Ingrese código: ");
        String codigo = sc.nextLine();
        if (buscarPorCodigo(codigo) != null) {
            System.out.println("Error: Código ya existe.");
            bitacora.registrar("Agregar Producto", false);
            return;
        }
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Categoría: ");
        String categoria = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt();
        sc.nextLine();
        if (precio <= 0 || cantidad <= 0) {
            System.out.println("Error: Precio o cantidad inválidos.");
            bitacora.registrar("Agregar Producto", false);
            return;
        }
        productos[contador++] = new Producto(nombre, categoria, precio, cantidad, codigo);
        System.out.println("Producto agregado con éxito.");
        bitacora.registrar("Agregar Producto", true);
    }

    public Producto buscarPorCodigo(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (productos[i].codigo.equalsIgnoreCase(codigo)) return productos[i];
        }
        return null;
    }

    public Producto[] getProductos() { return productos; }
    public int getContador() { return contador; }
}
