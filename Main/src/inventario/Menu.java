package inventario;

import java.util.Scanner;

public class Menu {

    Scanner sc = new Scanner(System.in);
    Inventario inv = new Inventario();

    public void iniciar() {

        int opcion;

        do{
            System.out.println("\n----------- Control logistico -----------");
            System.out.println("1. Registrar");
            System.out.println("2. Actualizar Stock");
            System.out.println("3. Mostrar Productos");
            System.out.println("4. Valor Total");
            System.out.println("5. Buscar");
            System.out.println("6. Producto caro/barato");
            System.out.println("7. Contar Categorias");
            System.out.println("8. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch(opcion){

                case 1:
                    inv.registrar(sc);
                    break;

                case 2:
                    inv.actualizarStock(sc);
                    break;

                case 3:
                    inv.mostrarProductos();
                    break;

                case 4:
                    inv.valorTotal();
                    break;

                case 5:
                    inv.buscarProducto(sc);
                    break;

                case 6:
                    inv.productoMayorMenor();
                    break;

                case 7:
                    inv.contarCategorias();
                    break;
                    
                case 8:
                    System.out.println("Saliendo del sistema...");            
                    break;
                    
                default:            
                    System.out.println("Opción inválida.");
            }
        }while(opcion!=8);
    }
}