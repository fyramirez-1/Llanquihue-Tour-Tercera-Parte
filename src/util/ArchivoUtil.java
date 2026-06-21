package util;

import model.Direccion;
import model.empleado;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ArchivoUtil {

    public static ArrayList<empleado> cargarEmpleados(String ruta) {

        ArrayList<empleado> empleados = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                Direccion direccion =
                        new Direccion(datos[2], datos[3]);

                empleado empleado =
                        new empleado(
                                datos[0],
                                datos[1],
                                direccion,
                                datos[4]);

                empleados.add(empleado);
            }

        } catch (IOException e) {

            System.out.println("Error al leer archivo: "
                    + e.getMessage());
        }

        return empleados;
    }
}