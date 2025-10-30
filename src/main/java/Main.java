
//import java.util.List;
import java.util.Scanner;
import model.Bicicleta;
import repository.BicicletaRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BicicletaRepository bicicletaRepo = new BicicletaRepository();

        int opcion = 0;
        do {
            System.out.println("Seleccione una opcion:");
            System.out.println("1. Agregar bicicleta");
            System.out.println("2. Visualizar bicicletas");
            System.out.println("3. Consultar bicicleta");
            System.out.println("4. Eliminar bicicleta");
            System.out.println("5. Actualizar bicicleta");
            System.out.println("6. Comprar bici");
            System.out.println("7. Adiosito");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre de la bicicleta: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Ingrese marca: ");
                    String marca = scanner.nextLine();

                    System.out.print("Ingrese tipo (montaña, ruta, eléctrica...): ");
                    String tipo = scanner.nextLine();

                    System.out.print("Ingrese color: ");
                    String color = scanner.nextLine();

                    System.out.print("Ingrese precio: ");
                    double precio = scanner.nextDouble();

                    System.out.print("Ingrese estado (1 = disponible, 0 = no disponible): ");
                    int estado = scanner.nextInt();
                    scanner.nextLine();

                    Bicicleta bici = new Bicicleta(nombre, marca, tipo, color, precio, estado);

                    bicicletaRepo.agregarBicicleta(bici);
                    break;

                case 2:
                    System.out.println("Bicicletas:");
                    for (Bicicleta b : bicicletaRepo.mostrarBicicletas()) {
                        System.out.println(
                                "ID: " + b.getId() +
                                        ", Nombre: " + b.getNombre() +
                                        ", Marca: " + b.getMarca() +
                                        ", Tipo: " + b.getTipo() +
                                        ", Color: " + b.getColor() +
                                        ", Precio: " + b.getPrecio() +
                                        ", Estado: " + (b.getEstado() == 1 ? "Disponible" : "No disponible"));
                    }
                    break;

                case 3:
                    System.out.println("Ingrese el nombre de la bicicleta a consultar:");
                    String nombreBuscar = scanner.nextLine();
                    Bicicleta bicicletaEncontrada = bicicletaRepo.mostrarBici(nombreBuscar);

                    if (bicicletaEncontrada != null) {
                        System.out.println("Bicicleta encontrada:");
                        System.out.println(
                                "ID: " + bicicletaEncontrada.getId() +
                                        ", Nombre: " + bicicletaEncontrada.getNombre() +
                                        ", Marca: " + bicicletaEncontrada.getMarca() +
                                        ", Tipo: " + bicicletaEncontrada.getTipo() +
                                        ", Color: " + bicicletaEncontrada.getColor() +
                                        ", Precio: " + bicicletaEncontrada.getPrecio() +
                                        ", Estado: "
                                        + (bicicletaEncontrada.getEstado() == 1 ? "Disponible" : "No disponible"));
                    } else {
                        System.out.println("Bicicleta no encontrada");
                    }
                    break;

                case 4:
                    System.out.println("Ingrese el ID de la bicicleta que desea eliminar:");
                    int eliminarId = scanner.nextInt();
                    scanner.nextLine();
                    BicicletaRepository.eliminarBicicleta(eliminarId);
                    break;

                case 5:
                    System.out.println("Ingrese el ID de la bicicleta que desea actualizar:");
                    int actualizarId = scanner.nextInt();
                    scanner.nextLine(); // limpiar el buffer

                    System.out.print("Ingrese el nuevo nombre: ");
                    String nuevoNombre = scanner.nextLine();

                    System.out.print("Ingrese la nueva marca: ");
                    String nuevaMarca = scanner.nextLine();

                    System.out.print("Ingrese el nuevo tipo (montaña, ruta, eléctrica, etc.): ");
                    String nuevoTipo = scanner.nextLine();

                    System.out.print("Ingrese el nuevo color: ");
                    String nuevoColor = scanner.nextLine();

                    System.out.print("Ingrese el nuevo precio: ");
                    double nuevoPrecio = scanner.nextDouble();

                    System.out.print("Ingrese el nuevo estado (1 = disponible, 0 = no disponible): ");
                    int nuevoEstado = scanner.nextInt();
                    scanner.nextLine();

                    Bicicleta bicicletaActualizar = new Bicicleta(actualizarId, nuevoNombre, nuevaMarca, nuevoTipo,
                            nuevoColor, nuevoPrecio, nuevoEstado);


                    BicicletaRepository.actualizarBicicleta(bicicletaActualizar);
                    break;
                case 6: 
                    System.out.println("Ingrese el ID de la bicicleta que desea comprar:");
                    int idCompra = scanner.nextInt();
                    scanner.nextLine();

                    bicicletaRepo.comprarBicicleta(idCompra);
                    break;
                case 7:
                    System.out.println("Ta luego, que duermas :D...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
            System.out.println("-------------------------------");
        } while (opcion != 7);
        scanner.close();
    }
}
