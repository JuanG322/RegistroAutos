/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrovehiculos.Controller;

import registrovehiculos.DAO.DAOVehiculo;
import registrovehiculos.DTO.DTOVehiculo;

import java.util.ArrayList;

public class VehiculoController {
    DAOVehiculo daoVehiculo = new DAOVehiculo();
            
    public boolean agregar(DTOVehiculo dtoVehiculo){
        return daoVehiculo.agregar(dtoVehiculo);
    }
    
    public DTOVehiculo buscar(String Placa){
        return daoVehiculo.buscar(Placa);
    }

    public boolean eliminar(String Placa){
        return daoVehiculo.eliminar(Placa);
    }

    public ArrayList<DTOVehiculo> mostrarTodos(){
        return daoVehiculo.mostrarTodos();
    }
}
