package org.example;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "empleados")
public class EmpleadoWrapper {
    private List<Empleado> listaEmpleado = new ArrayList<>();

    public EmpleadoWrapper() {
    }

    public EmpleadoWrapper(List<Empleado> listaEmpleado) {
        this.listaEmpleado = listaEmpleado;
    }

    @XmlElement(name = "empleado")
    public List<Empleado> getListaEmpleado() {
        return listaEmpleado;
    }

    public void setListaEmpleado(List<Empleado> listaEmpleado) {
        this.listaEmpleado = listaEmpleado;
    }

}
