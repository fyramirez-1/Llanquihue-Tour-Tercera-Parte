package model;

public class GuiaTuristico extends persona implements Registrable {

    private String idioma;
    private int experiencia;

    public GuiaTuristico(String nombre,
                         String rut,
                         Direccion direccion,
                         String idioma,
                         int experiencia) {

        super(nombre, rut, direccion);

        this.idioma = idioma;
        this.experiencia = experiencia;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    @Override
    public String mostrarResumen() {

        return "----- GUÍA TURÍSTICO -----"
                + "\nNombre: " + getNombre()
                + "\nRut: " + getRut()
                + "\nIdioma: " + idioma
                + "\nExperiencia: " + experiencia + " años";
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
