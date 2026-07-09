package model;

public class ColaboradorExterno extends persona implements Registrable {

    private String empresa;
    private String especialidad;

    public ColaboradorExterno(String nombre,
                              String rut,
                              Direccion direccion,
                              String empresa,
                              String especialidad) {

        super(nombre, rut, direccion);

        this.empresa = empresa;
        this.especialidad = especialidad;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String mostrarResumen() {

        return "----- COLABORADOR EXTERNO -----"
                + "\nNombre: " + getNombre()
                + "\nRut: " + getRut()
                + "\nEmpresa: " + empresa
                + "\nEspecialidad: " + especialidad;
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}