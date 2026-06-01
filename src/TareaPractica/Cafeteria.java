package TareaPractica;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;

public class
Cafeteria implements CrudPedido{
    private String nombreCafeteria;

    public Cafeteria(String nombreCafeteria) {
        this.nombreCafeteria = nombreCafeteria;
        clientes = new HashSet<>();
        mapaPedidos = new HashMap<>();
    }
    public String getNombreCafeteria() {
        return nombreCafeteria;
    }
    public void setNombreCafeteria(String nombreCafeteria){
        this.nombreCafeteria = nombreCafeteria;
    }
    Scanner sc = new Scanner(System.in);
    Map<String, Double> mapaPedidos = new HashMap<>();
    HashSet<Cliente> clientes = new HashSet<>();

    @Override
    public void registrarPedido(String correo, double consumo) {
        boolean existe = false;
        for(Cliente c : clientes){
            if(c.getCorreo().equalsIgnoreCase(correo)){
                existe = true;
                break;
            }
        }
        if(!existe){
            System.out.println("El cliente no existe");
            return;
        }

        if(consumo <= 0){
            System.out.println("Consumo inválido");
            return;
        }

        mapaPedidos.put(correo, consumo);
        System.out.println("Pedido registrado");
    }
    @Override
    public void actualizarPedido(String correo, double nuevoConsumo){
        for(Cliente cliente : clientes){
            if(cliente.getCorreo().equalsIgnoreCase(correo)){
                if(!mapaPedidos.containsKey(correo)){
                    System.out.println("El pedido no existe");
                    return;
                }
                if(nuevoConsumo <= 0){
                    System.out.println("Consumo invalido");
                    return;
                }
                mapaPedidos.put(correo, nuevoConsumo);
                System.out.println("Pedido actualizado correctamente");
            }
        }
    }
    @Override
    public void eliminarPedido(String correo){
        boolean encontrar = false;
        for(Cliente cliente : clientes){
            if(cliente.getCorreo().equalsIgnoreCase(correo)){
                encontrar = true;
                break;
            }
        }
        if(!encontrar){
            System.out.println("Cliente no encontrado");
            return;
        }
        if(!mapaPedidos.containsKey(correo)){
            System.out.println("El pedido no existe");
            return;
        }
        mapaPedidos.remove(correo);
        System.out.println("Pedido eliminado correctamente");

    }
    @Override
    public double promedioConsumo(){
        double suma = 0;
        if(mapaPedidos.isEmpty()){
            System.out.println("No hay datos disponibles");
            return 0;
        }
        for(double consumo : mapaPedidos.values()){
            suma += consumo;
        }
        return suma / mapaPedidos.size();
    }
    @Override
    public void mejorCliente(){
        double mayorPedido = 0;
        String mejorCorreo = "";
        if(mapaPedidos.isEmpty()){
            System.out.println("No hay pedidos registrados");
            return;
        }
        for(Map.Entry<String, Double>  pedido : mapaPedidos.entrySet()){
            if(pedido.getValue() > mayorPedido){
                mayorPedido = pedido.getValue();
                mejorCorreo = pedido.getKey();
            }
        }
        System.out.println("Correo: " + mejorCorreo);
        System.out.println("Consumo: " + mayorPedido);
    }
}
