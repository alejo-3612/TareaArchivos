import clases.Cliente;
import clases.Portafolio;
import clases.Producto;
import clases.Proveedor;
import persistencia.Persistencia;
import persistencia.PersistenciaLectura;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Portafolio portafolio = PersistenciaLectura.leer ("Portafolio.dat");
        if (portafolio == null) {
            portafolio = new Portafolio(50,50,100);
        }
        int opcion;
        boolean salir = false;
        while (!salir) {
            System.out.println("      MENU    ");
            System.out.println("1. Registrar proveedor");
            System.out.println("2. Registrar cliente");
            System.out.println("3. Registrar producto");
            System.out.println("4. Listar proveedores");
            System.out.println("5. Listar clientes");
            System.out.println("6. Listar productos");
            System.out.println("7. Buscar producto por código");
            System.out.println("8. Aumentar stock");
            System.out.println("9. Vender producto");
            System.out.println("10. Guardar");
            System.out.println("11. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            try {
                switch (opcion) {
                    case 1:
                        System.out.println("ID del proveedor:");
                        int idProveed = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Nombre del proveedor:");
                        String nombreProveedor = sc.nextLine();
                        System.out.println("Telefono del proveedor:");
                        String telProveedor = sc.nextLine();
                        portafolio.agregarProveedor(new Proveedor(idProveed,nombreProveedor,telProveedor));
                        System.out.println("Proveedor creado");
                        break;
                    case 2:
                        System.out.println("ID del cliente:");
                        int idCliente = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Nombre del cliente:");
                        String nombreCliente = sc.nextLine();
                        System.out.println("Email del cliente:");
                        String emailCliente = sc.nextLine();
                        portafolio.agregarCliente(new Cliente(idCliente,nombreCliente,emailCliente));
                        System.out.println("Cliente creado");
                        break;
                    case 3:
                        System.out.println("Codigo del producto:");
                        int codigoProducto = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Nombre del producto:");
                        String nombreProducto = sc.nextLine();
                        System.out.println("Precio del producto:");
                        double precioProducto = sc.nextDouble();
                        System.out.println("Stock del producto:");
                        int stockProducto = sc.nextInt();
                        System.out.println("ID del proveedor:");
                        int idProveedor = sc.nextInt();
                        portafolio.agregarProducto(new Producto(codigoProducto,nombreProducto,precioProducto,stockProducto,idProveedor));
                        System.out.println("Producto creado");
                        break;
                    case 4:
                        portafolio.listarProveedores();
                        break;
                    case 5:
                        portafolio.listarClientes();
                        break;
                    case 6:
                        portafolio.listarProductos();
                        break;
                    case 7:
                        System.out.println("Codigo del producto:");
                        int codigoProducto2 = sc.nextInt();
                        Producto p = portafolio.buscarProducto(codigoProducto2);
                        if (p != null) {
                            System.out.println(p);
                        }else {
                            System.out.println("Producto no encontrado");
                        }
                        break;
                    case 8:
                        System.out.println("Codigo del producto:");
                        int codigoProducto3 = sc.nextInt();
                        System.out.println("Cantidad del producto:");
                        int cantidadProducto = sc.nextInt();
                        int cantidadAumentarStock = sc.nextInt();
                        portafolio.aumentarStockProducto(codigoProducto3,cantidadAumentarStock);
                        System.out.println("Stock actualizado");
                        break;
                    case 9:
                        System.out.println("Codigo del producto:");
                        int codigoProducto4 = sc.nextInt();
                        System.out.println("Cantidad del producto:");
                        int cantidadProducto2 = sc.nextInt();
                        int cantidadVender = sc.nextInt();
                        portafolio.venderProducto(codigoProducto4,cantidadVender);
                        System.out.println("Venta realizada");
                        break;
                    case 10:
                        Persistencia.guardar("Portafolio.dat",portafolio);
                        break;
                    case 11:
                        Persistencia.guardar("Portafolio.dat",portafolio);
                        salir = true;
                        break;
                        default:
                            System.out.println("Opcion invalida");
                }

            }catch (Exception e) {
                System.out.println("Error " +e.getMessage());
            }

        }

    }
}