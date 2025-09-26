/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrovehiculos;

import registrovehiculos.Controller.VehiculoController;
import registrovehiculos.DTO.DTOVehiculo;

import java.util.ArrayList;
import java.util.Scanner;

public class RegistroVehiculos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VehiculoController VController = new VehiculoController();
        int opcion = 0;
        String placa = "";
        boolean flag;

        while (opcion != 5) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Agregar Vehiculo");
            System.out.println("2. Buscar Vehiculo");
            System.out.println("3. Eliminar Vehiculo");
            System.out.println("4. Mostar Vehiculos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Has seleccionado: Agregar  Vehiculo");
                    System.out.println("Ingrese la placa del vehiculo");
                    placa = sc.nextLine();
                    DTOVehiculo Vehiculo = new DTOVehiculo(placa);
                    flag = VController.agregar(Vehiculo);
                    if (flag) {
                        System.out.println("Vehiculo con la placa "+placa+" agregado correctamente");
                    }
                    else{
                        System.out.println("Vehiculo no agregado");
                    }
                    break;

                case 2:
                    System.out.println("Has seleccionado: Buscar Vehiculo");
                    System.out.println("Ingrese la placa del vehiculo");
                    placa = sc.nextLine();
                    DTOVehiculo vehiculo = VController.buscar(placa);
                    if(vehiculo!=null){
                        System.out.println("Vehiculo con la placa "+placa+" encontrado");
                    }
                    else{
                        System.out.println("Vehiculo no encontrado");
                    }
                    break;

                case 3:
                    System.out.println("Has seleccionado: Eliminar  Vehiculo");
                    System.out.println("Ingrese la placa del vehiculo");
                    placa = sc.nextLine();
                    flag = VController.eliminar(placa);
                    if (flag) {
                        System.out.println("Vehiculo con la placa "+placa+" eliminado correctamente");
                    }
                    else{
                        System.out.println("Error eliminando vehiculo");
                    }
                    break;
                case 4:
                    System.out.println("Has seleccionado: Mostrar  Vehiculo");
                    ArrayList<DTOVehiculo> listaVehiculos = VController.mostrarTodos();
                    if(listaVehiculos.isEmpty()){
                        System.out.println("No hay vehiculos en la lista");
                    }
                    else{
                        System.out.println("Vehiculos registrados: ");
                        for (DTOVehiculo dtoVehiculo : listaVehiculos){
                            System.out.println("- "+dtoVehiculo.getPlaca());
                        }
                    }
                    break;
                case 5:
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida. Por favor ingrese un número del 1 al 4.");
                    break;
            }

        }
    }
    
}
