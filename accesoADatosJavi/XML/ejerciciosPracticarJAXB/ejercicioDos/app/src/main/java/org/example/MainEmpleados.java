package org.example;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

public class MainEmpleados {
    public static void main(String[] args) {
        File archivoXML = new File("../../empleados.xml");
        try {
            JAXBContext contextoClase = JAXBContext.newInstance(EmpleadoWrapper.class);
            List<Empleado> empleadosIniciales = new ArrayList<>();

            empleadosIniciales.add(new Empleado(1, "Ana López", "Informática", 24000.0));
            empleadosIniciales.add(new Empleado(2, "Ana 2", "Informatica2", 25000.0));
            empleadosIniciales.add(new Empleado(3, "Ana 3", "Informática3", 26000.0));
            empleadosIniciales.add(new Empleado(4, "Ana 4", "Informática4", 27000.0));

            Marshaller marshaller = contextoClase.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            marshaller.marshal(new EmpleadoWrapper(empleadosIniciales), archivoXML);

            Unmarshaller unmarshaller = contextoClase.createUnmarshaller();
            EmpleadoWrapper wrapper = (EmpleadoWrapper) unmarshaller.unmarshal(archivoXML);
            List<Empleado> listaMemoriaEmpleados = wrapper.getListaEmpleado();

        } catch (JAXBException e) {
            System.err.println("Error" + e);
        }
    }
}
