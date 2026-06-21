package service;

import model.empleado;
import java.util.ArrayList;

public class EmpleadoService {

    private ArrayList<empleado> empleados;

    public EmpleadoService() {

        empleados = new ArrayList<>();
    }

    public ArrayList<empleado> getEmpleados() {
        return empleados;
    }

    public void agregarEmpleado(empleado empleado) {

        empleados.add(empleado);
    }

    public void mostrarEmpleados() {

        for (empleado e : empleados) {

            System.out.println(e);
            System.out.println("-------------------");
        }
    }

    public empleado buscarPorRut(String rut) {

        for (empleado e : empleados) {

            if (e.getRut().equals(rut)) {
                return e;
            }
        }

        return null;
    }
}