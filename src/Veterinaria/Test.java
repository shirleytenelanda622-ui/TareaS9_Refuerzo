package Veterinaria;

import CanchasDeportivas.ReservaCancha;

import java.util.Scanner;

public class Test{
    Scanner sc = new Scanner(System.in);
    ControlVacunas control = new ControlVacunas();
    int opcion = 0;
    public void menu(){
        do{
            System.out.println("\n===== MENU =====");
            System.out.println("1. Registrar mascota");
            System.out.println("2. Registrar vacunas");
            System.out.println("3. Actualizar vacuna");
            System.out.println("4. Eliminar vacuna");
            System.out.println("5. Calcular cuantos gatos");
            System.out.println("6. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion){
                case 1:
                    control.registrar();
                    break;
                case 2:
                    control.registrarVacuna();
                    break;
                case 3:
                    control.actualizarVacuna();
                    break;
                case 4:
                    control.eliminarVacuna();
                    break;
                case 5:
                    System.out.println("\nTotal de gatos registrados: " + control.calcularTotalGatos());
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 7);
        sc.close();
    }
}
