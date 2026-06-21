package app;

import model.empleado;
import service.EmpleadoService;
import util.ArchivoUtil;

public class main {

    public static void main(String[] args) {

        EmpleadoService servicio = new EmpleadoService();

        // Cargar empleados desde el archivo CSV
        servicio.getEmpleados().addAll(
                ArchivoUtil.cargarEmpleados("data/empleados.csv"));

        System.out.println("LISTA DE EMPLEADOS");
        System.out.println("===================");

        servicio.mostrarEmpleados();

        System.out.println("\nBUSQUEDA POR RUT");
        System.out.println("===================");

        empleado encontrado =
                servicio.buscarPorRut("11111111-1");

        if (encontrado != null) {

            System.out.println(encontrado);

        } else {

            System.out.println("Empleado no encontrado");
        }
    }
}