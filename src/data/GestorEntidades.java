package data;

import model.Registrable;

import java.util.ArrayList;


public class GestorEntidades {


    private ArrayList<Registrable> entidades;



    public GestorEntidades() {

        entidades = new ArrayList<>();

    }



    public void agregarEntidad(Registrable entidad) {

        entidades.add(entidad);

    }



    public String mostrarTodas() {


        String texto = "";


        if (entidades.isEmpty()) {

            return "No existen entidades registradas.";

        }



        for (Registrable entidad : entidades) {


            texto += entidad.mostrarResumen() + "\n\n";


        }


        return texto;

    }

}
