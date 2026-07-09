package ui;

import data.GestorEntidades;
import model.Direccion;
import model.GuiaTuristico;
import model.Vehiculo;

import javax.swing.JOptionPane;


public class MenuGUI {

    private GestorEntidades gestor;


    public MenuGUI() {

        gestor = new GestorEntidades();

    }



    public void iniciar() {

        int opcion;


        do {

            String menu = """
                    --- LLANQUIHUE TOUR ---
                    
                    1. Agregar guía turístico
                    2. Agregar vehículo
                    3. Mostrar entidades
                    4. Salir
                    
                    Seleccione una opción:
                    """;


            opcion = Integer.parseInt(
                    JOptionPane.showInputDialog(menu)
            );


            switch (opcion) {


                case 1:

                    agregarGuia();

                    break;


                case 2:

                    agregarVehiculo();

                    break;


                case 3:

                    mostrarEntidades();

                    break;


                case 4:

                    JOptionPane.showMessageDialog(
                            null,
                            "Programa finalizado"
                    );

                    break;


                default:

                    JOptionPane.showMessageDialog(
                            null,
                            "Opción inválida"
                    );

            }


        } while (opcion != 4);

    }





    private void agregarGuia() {


        String nombre = JOptionPane.showInputDialog(
                "Ingrese nombre del guía:"
        );


        String rut = JOptionPane.showInputDialog(
                "Ingrese RUT del guía:"
        );


        String calle = JOptionPane.showInputDialog(
                "Ingrese calle y número:"
        );


        String ciudad = JOptionPane.showInputDialog(
                "Ingrese ciudad:"
        );


        String especialidad = JOptionPane.showInputDialog(
                "Ingrese especialidad del guía:"
        );


        int experiencia = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Ingrese años de experiencia:"
                )
        );



        Direccion direccion = new Direccion(
                calle,
                ciudad
        );



        GuiaTuristico guia = new GuiaTuristico(
                nombre,
                rut,
                direccion,
                especialidad,
                experiencia
        );



        gestor.agregarEntidad(guia);



        JOptionPane.showMessageDialog(
                null,
                "Guía agregado correctamente"
        );

    }





    private void agregarVehiculo() {


        String tipo = JOptionPane.showInputDialog(
                "Ingrese tipo de vehículo:"
        );


        String patente = JOptionPane.showInputDialog(
                "Ingrese patente del vehículo:"
        );


        int capacidad = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Ingrese capacidad de pasajeros:"
                )
        );



        Vehiculo vehiculo = new Vehiculo(
                tipo,
                patente,
                capacidad
        );



        gestor.agregarEntidad(vehiculo);



        JOptionPane.showMessageDialog(
                null,
                "Vehículo agregado correctamente"
        );

    }





    private void mostrarEntidades() {


        String resultado = gestor.mostrarTodas();



        JOptionPane.showMessageDialog(
                null,
                resultado
        );

    }


}