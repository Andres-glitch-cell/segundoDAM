package org.example;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

public class MainVehiculos {
    public static void main(String[] args) {
        File archivoXML = new File("../../vehiculos.xml");

        try {
            List<Vehiculo> listaVehiculos = new ArrayList<>();
            listaVehiculos.add(new Vehiculo("1234-ABC", "Tesla", "Modelo 1", 29900.00, true));
            listaVehiculos.add(new Vehiculo("5678-DFG", "Audi", "Modelo2", 129900.00, false));

            VehiculoWrapper wrapper = new VehiculoWrapper(listaVehiculos);
            JAXBContext contextoClase = JAXBContext.newInstance(VehiculoWrapper.class);
            Marshaller marshaller = contextoClase.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            marshaller.marshal(wrapper, archivoXML);

            System.out.println("\nVehiculos Eléctricos de Menos de 30.000 €");
            Unmarshaller unmarshaller = contextoClase.createUnmarshaller();
            VehiculoWrapper cocheLeido = (VehiculoWrapper) unmarshaller.unmarshal(archivoXML);

            for (Vehiculo vehiculo : cocheLeido.getListaVehiculos()) {
                if (vehiculo.isElectrico() && vehiculo.getPrecio() < 300000.00) {
                    System.out.println(
                            "[ " + vehiculo.getMatricula() + " ] " + vehiculo.getMarca() + " | " + vehiculo.getModelo()
                                    + " | Precio total: " + vehiculo.getPrecio() + " €");
                }
            }
        } catch (JAXBException e) {
            System.err.println("Error en el proceso" + e);
        }
    }
}
