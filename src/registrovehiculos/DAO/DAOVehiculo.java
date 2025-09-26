/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrovehiculos.DAO;

import registrovehiculos.DTO.DTOVehiculo;

import java.util.ArrayList;


public class DAOVehiculo {
    private final int TAMAÑO_MAXIMO = 20;
    private DTOVehiculo[] arrayVehiculos = new DTOVehiculo[TAMAÑO_MAXIMO];

    ArrayList<DTOVehiculo> ListaVehiculos = new ArrayList<>();

    public boolean agregar(DTOVehiculo dtoVehiculo){
        if(buscar(dtoVehiculo.getPlaca()) == null){
            ListaVehiculos.add(dtoVehiculo);
            sincronizarArray();
            return true;
        }
        else {
            return false;
        }
    }
    
    public DTOVehiculo buscar(String Placa){
        for(DTOVehiculo dtoVehiculo:ListaVehiculos){
            if(dtoVehiculo.getPlaca().equals(Placa)){
                return dtoVehiculo;
            }
        }
        return null;
    }

    public boolean eliminar(String Placa){
        if(buscar(Placa) != null ){
            ListaVehiculos.remove(buscar(Placa));
            sincronizarArray();
            return true;
        }
        else {
            return false;
        }
    }

    public ArrayList<DTOVehiculo> mostrarTodos(){
        return ListaVehiculos;
    }

    private void sincronizarArray(){
        for(int i = 0; i < ListaVehiculos.size() && i < TAMAÑO_MAXIMO; i++) {
            arrayVehiculos[i] = ListaVehiculos.get(i);
        }
        for(int i2 = ListaVehiculos.size(); i2 < TAMAÑO_MAXIMO; i2++){
            arrayVehiculos[i2] = null;
        }
    }
}
