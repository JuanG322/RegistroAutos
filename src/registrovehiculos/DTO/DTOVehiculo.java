/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrovehiculos.DTO;

public class DTOVehiculo {
    private String Placa;
    
    public DTOVehiculo() {
    }

    public DTOVehiculo(String Placa) {
        this.Placa = Placa;
    }
    
    public String getPlaca() {
        return Placa;
    }

    public void setPlaca(String Placa) {
        this.Placa = Placa;
    }
}


