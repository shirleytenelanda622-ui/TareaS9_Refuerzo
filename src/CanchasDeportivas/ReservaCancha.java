package CanchasDeportivas;

import java.util.*;

public class ReservaCancha implements CrudReserva {
    HashSet<Cliente> clientes = new HashSet<>();
    HashMap<String, Integer> reservas = new HashMap<>();
    Scanner sc = new Scanner(System.in);
    @Override
    public void registrar(){
        System.out.println("\n--- Registrar Cliente ---");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        for(Cliente cliente : clientes){
            if(cliente.getNombre().equalsIgnoreCase(nombre)){
                System.out.println("Error: Cliente ya existe");
                return;
            }
        }
        System.out.print("Cedula: ");
        String cedula = sc.nextLine();
        for(Cliente cliente : clientes){
            if(cliente.getNombre().equalsIgnoreCase(cedula)){
                System.out.println("Error: Cliente ya existe");
                return;
            }
        }
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Telefono: ");
        String telefono = sc.nextLine();
        try {
            Integer.parseInt(telefono);
        } catch (NumberFormatException e){
            System.out.println("Solo permiten numeros");
            return;
        }
        System.out.print("Horas: ");
        int horas = sc.nextInt();
        if(horas < 1 || horas > 5){
            System.out.println("Error: debe estar dentro del rango de (1 a 5)");
            return;
        }
        sc.nextLine();

        Cliente cliente = new Cliente(nombre, cedula, edad, telefono, horas);
        reservas.put(cedula, horas);
        clientes.add(cliente);
    }

    @Override
    public void mostrar(){
        if(clientes.isEmpty()){
            System.out.println("No hay datos disponibles");
            return;
        }
        for(Cliente cliente : clientes){
            System.out.println(cliente);
        }
    }

    @Override
    public void actualizar(){
        System.out.println("\n--- ACTUALIZAR ---");
        System.out.print("Ingrese cedula a actualizar: ");
        String cedulaBuscar = sc.nextLine();
        boolean encontrar = false;
        for(Cliente cliente : clientes){
            if(cliente.getCedula().equalsIgnoreCase(cedulaBuscar)){
                encontrar = true;
                System.out.print("Ingresar nuevo nombre: ");
                String nuevoNombre = sc.nextLine();
                System.out.print("Nueva edad: ");
                int nuevaEdad = sc.nextInt();
                sc.nextLine();
                System.out.print("Nuevo telefono: ");
                String nuevoTelefono = sc.nextLine();
                System.out.print("Nuevas horas: ");
                int nuevaHoras = sc.nextInt();
                sc.nextLine();
                cliente.setNombre(nuevoNombre);
                cliente.setEdad(nuevaEdad);
                cliente.setHoras(nuevaHoras);
                cliente.setTelefono(nuevoTelefono);
                reservas.put(cliente.getCedula(), nuevaHoras);
                break;
            }
        }
        if(!encontrar){
            System.out.println("Reserva no encontrada");
        }
    }
    @Override
    public void eliminarReserva(){
        System.out.println("\n--- ELIMINAR ---");
        System.out.print("Ingrese cedula a eliminar: ");
        String cedulaEliminar = sc.nextLine();
        boolean encontrar = false;
        for(Cliente cliente : clientes){
            if(cliente.getCedula().equalsIgnoreCase(cedulaEliminar)){
                encontrar = true;
                reservas.remove(cedulaEliminar);
                break;
            }
        }
        if(!encontrar){
            System.out.println("Reserva no encontrada");
        }
    }
    @Override
    public double calcularTotalHoras(){
        if(reservas.isEmpty()){
            System.out.println("No hay reservas");
            return 0;
        }
        int total = 0;
        for(Integer horas : reservas.values()){
            total += horas;
        }
        return total;
    }
    @Override
    public void clienteMayorReserva(){
        if(reservas.isEmpty()){
            System.out.println("No hay reservas");
            return;
        }
        String mayor = "";
        int mayorHoras = 0;
        for(Map.Entry<String, Integer> reserva : reservas.entrySet()){
            if(reserva.getValue() > mayorHoras){
                mayorHoras = reserva.getValue();
                mayor = reserva.getKey();
            }
        }
        for(Cliente cliente : clientes){
            if(cliente.getCedula().equalsIgnoreCase(mayor)){
                System.out.println("Cliente con mayor reserva: ");
                System.out.println(cliente);
                System.out.println("Horas reservadas: " + mayorHoras);
                break;
            }
        }
    }
}
