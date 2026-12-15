package org.example;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "vehiculos")

public class VehiculoWrapper {
    private List<Vehiculo> listaVehiculos = new ArrayList<>();

    public VehiculoWrapper() {

    }

    public VehiculoWrapper(List<Vehiculo> listaVehiculos) {
        this.listaVehiculos = listaVehiculos;
    }

    @XmlElement(name = "vehiculo")
    public List<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    public void setListaVehiculos(List<Vehiculo> listaVehiculos) {
        this.listaVehiculos = listaVehiculos;
    }

}
