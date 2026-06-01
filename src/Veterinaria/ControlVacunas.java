package Veterinaria;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;

public class ControlVacunas implements CrudVacuna {

    HashSet<Mascota> mascotas = new HashSet<>();
    HashMap<String, String> vacunas = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    @Override
    public void registrar() {

        System.out.println("\n----- REGISTRAR MASCOTA -----");
        System.out.println("Tipo:");
        System.out.println("   1. Perro");
        System.out.println("   2. Gato");
        System.out.println("   3. Conejo");
        System.out.println("   4. Otro");
        System.out.print("Escriba el tipo: ");
        String tipo = sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();

        System.out.print("Codigo: ");
        String codigo = sc.nextLine();

        for(Mascota mascota : mascotas){
            if(mascota.getCodigo().equalsIgnoreCase(codigo)){
                System.out.println("Error: Mascota ya registrada.");
                return;
            }
        }

        Mascota mascota = new Mascota(tipo, nombre, edad, codigo);
        mascotas.add(mascota);

        System.out.println("Mascota registrada correctamente.");
    }

    @Override
    public void registrarVacuna() {

        System.out.print("Codigo: ");
        String codigo = sc.nextLine();

        boolean existe = false;

        for(Mascota mascota : mascotas){
            if(mascota.getCodigo().equalsIgnoreCase(codigo)){
                existe = true;
                break;
            }
        }

        if(!existe){
            System.out.println("No se puede vacunar. Mascota inexistente.");
            return;
        }

        System.out.print("Esta vacunado? (si/no): ");
        String vacuna = sc.nextLine();

        vacunas.put(codigo, vacuna);

        System.out.println("Vacuna registrada correctamente.");
    }

    @Override
    public void mostrarVacuna() {
        if(vacunas.isEmpty()){
            System.out.println("No hay datos disponibles.");
            return;
        }
        for(Map.Entry<String, String> vacuna : vacunas.entrySet()){
            System.out.println("Codigo: " + vacuna.getKey());
            System.out.println("Estado: " + vacuna.getValue());
            System.out.println("------------------");
        }
    }
    @Override
    public void actualizarVacuna() {
        System.out.print("Codigo a actualizar: ");
        String codigo = sc.nextLine();
        if(!vacunas.containsKey(codigo)){
            System.out.println("Vacuna inexistente.");
            return;
        }
        System.out.print("Nuevo estado (si/no): ");
        String vacuna = sc.nextLine();
        vacunas.put(codigo, vacuna);
        System.out.println("Vacuna actualizada correctamente.");
    }

    @Override
    public void eliminarVacuna() {
        System.out.print("Ingresar codigo a eliminar: ");
        String codigo = sc.nextLine();
        if(!vacunas.containsKey(codigo)){
            System.out.println("Vacuna inexistente.");
            return;
        }
        vacunas.remove(codigo);
        System.out.println("Vacuna eliminada correctamente.");
    }

    @Override
    public double calcularTotalGatos() {
        int total = 0;
        for(Mascota mascota : mascotas){
            if(mascota.getTipo().equalsIgnoreCase("Gato")){
                total++;
            }
        }
        return total;
    }
}
