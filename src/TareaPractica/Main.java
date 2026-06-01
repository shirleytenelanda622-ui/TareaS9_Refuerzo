package TareaPractica;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cafeteria cafeteria = new Cafeteria("Smart Cofee");
        HashSet<Cliente> clientes = new HashSet<>();
        Map <String, Double> mapaPedidos = new HashMap<>();
        int opcion;
        try {
            do {
                System.out.println("\n====== SMART COFFEE =====");
                System.out.println("1. Registrar cliente");
                System.out.println("2. Mostrar clientes");
                System.out.println("3. Registrar pedido");
                System.out.println("4. Actualizar pedido");
                System.out.println("5. Eliminar pedido");
                System.out.println("6. Mostrar promedio de consumo");
                System.out.println("7. Mostrar mejor cliente");
                System.out.println("8. Buscar cliente por correo");
                System.out.println("9. Mostrar pedidos registrados");
                System.out.println("10. Salir");
                System.out.print("Opcion: ");
                opcion = sc.nextInt();
                sc.nextLine();
                switch (opcion){
                    case 1:
                        System.out.println("\n--- Ingresar cliente ----");
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Correo: ");
                        String correo = sc.nextLine();
                        System.out.print("Edad: ");
                        int edad = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Codigo cliente: ");
                        int codigoCliente = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Tipo de membresia (Gold / Silver /Premium): ");
                        String membresia = sc.nextLine();
                        Cliente cliente = new Cliente(nombre, correo, edad, codigoCliente, membresia);
                        clientes.add(cliente);
                        break;
                    case 2:
                        for(Cliente cliente1 : clientes){
                            System.out.println("Nombre: " + cliente1);
                        }
                        break;
                    case 3:
                        System.out.print("Ingrese el correo: ");
                        String correoBuscar = sc.nextLine();
                        System.out.print("Ingrese el consumo: ");
                        double consumo = sc.nextDouble();
                        sc.nextLine();
                        cafeteria.registrarPedido(correoBuscar, consumo);
                        break;
                    case 4:
                        System.out.print("Ingrese el correo a actualizar: ");
                        String correoActualizar = sc.nextLine();
                        System.out.print("Nuevo consumo: ");
                        double nuevoConsumo = sc.nextDouble();
                        cafeteria.actualizarPedido(correoActualizar, nuevoConsumo);
                        break;
                    case 5:
                        System.out.print("Ingrese correo a eliminar: ");
                        String correoEliminar = sc.nextLine();
                        cafeteria.eliminarPedido(correoEliminar);
                        break;
                    case 6:
                        System.out.println("\n--- Promedio del consumo ---");
                        System.out.println("Promedio: " + cafeteria.promedioConsumo());
                        break;
                    case 7:
                        cafeteria.mejorCliente();
                        break;
                    case 8:
                        System.out.print("Ingrese el correo: ");
                        String buscarCorreo = sc.nextLine();
                        boolean encontrado = false;
                        for(Cliente cliente1 : clientes){
                            if(cliente1.getCorreo().equalsIgnoreCase(buscarCorreo)){
                                System.out.println("Cliente encontrado");
                                System.out.println("Cliente: " + cliente1);
                                encontrado = true;
                                break;
                            }
                        }
                        if(!encontrado){
                            System.out.println("Cliente no encontrado");
                        }
                        break;
                    case 9:
                        if(mapaPedidos.isEmpty()){
                            System.out.println("No hay pedidos registrados");
                        } else {
                            for(Map.Entry<String, Double > pedido : mapaPedidos.entrySet()){
                                System.out.println("Correo: " + pedido.getKey());
                                System.out.println("Consumo: " + pedido.getValue());
                                System.out.println("-------------------------------------");
                            }
                        }
                        break;
                }
            } while (opcion != 10);
        } catch (NumberFormatException o){
            System.out.println("Error. El texto no es un numero valido");
        } catch (ArithmeticException o){
            System.out.println("Error. No se puede ingresar cero");
        } catch (InputMismatchException o){
            System.out.println("Error. Solo se puede ingresar numeros");
        }
    }
}