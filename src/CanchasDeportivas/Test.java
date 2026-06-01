package CanchasDeportivas;

import java.util.Scanner;

public class Test{
    Scanner sc = new Scanner(System.in);
    ReservaCancha reserva = new ReservaCancha();
    int opcion = 0;
    public void menu(){
        do{
            System.out.println("\n===== MENU =====");
            System.out.println("1. Registrar reserva");
            System.out.println("2. Mostrar reservas");
            System.out.println("3. Actualizar reserva");
            System.out.println("4. Eliminar reserva");
            System.out.println("5. Calcular total de horas");
            System.out.println("6. Cliente con mayor reserva");
            System.out.println("7. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion){
                case 1:
                    reserva.registrar();
                    break;
                case 2:
                    reserva.mostrar();
                    break;
                case 3:
                    reserva.actualizar();
                    break;
                case 4:
                    reserva.eliminarReserva();
                    break;
                case 5:
                    System.out.println("\nTotal de horas: " + reserva.calcularTotalHoras());
                    break;
                case 6:
                    reserva.clienteMayorReserva();
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 7);
        sc.close();
    }
}
