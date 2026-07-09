Llanquihue

👤 Autor del proyecto
Nombre completo: Fernanda Yael Ramirez Pavez
Carrera: Analisis y programacion 
Sede: Online 

 //Descripcion 
 Esta entrega corresponde a un sistema desarrollado en Java para la gestión de entidades de la agencia turística "Llanquihue Tour".
El programa permite registrar y visualizar información de guías turísticos y vehículos mediante una interfaz gráfica desarrollada con "JOptionPane".
El proyecto aplica conceptos de Programación Orientada a Objetos como interfaces, herencia, polimorfismo, encapsulamiento y uso de colecciones mediante "ArrayList".


 //Estructura 
 Se organiza en los siguientes paquetes
 
 -Model 
 Contiene las clases principales
 Persona: clase
 Direccion: clase 
 Empleado: clase
 Registrable: define el metodo "mostrarResumen" de esta manera distintas entidades pueden ser gestionadas.
 GuiaTuristico: Clase que hereda de persona e implementa interfaz registrable y contiene informacion del guia como los años de experiencia.
 Vehiculo: Implementa la interfaz Registrable y almacena la informacion del vehiculo como patente, capacidad y marca.

 -Data
 GestorEntiedades: Administra las entidades utilizando ArrayList permitiendo agregar y recorrer objetos mediante polimorfismo.

 -App
 Main: clase donde se crean los objetos y ejecuta el programa.

 -Service
 EmpleadoService: nos permite agregar informacion y buscar registros de empleados.

 -Util
ArchivoUtil: permite leer datos de .csv y cargarlos en objetos.

-Data
empleados.csv: contiene datos de empleados.

-UI
MenuGUI: Esta clase es encargada de la interfaz grafica utilizando JOptionPane, la cual permite agregar entidades, ingresar datos y mostar informacion registrada. 

 //Funcion 
 - Registrar guías turísticos.
- Registrar vehículos.
- Almacenar objetos mediante un ArrayList<Registrable.
- Mostrar información de las entidades registradas.
- Utilizar polimorfismo mediante la interfaz Registrable.
- Diferenciar tipos de objetos mediante la lógica de clases implementadas.
- Interactuar con el usuario mediante ventanas gráficas utilizando JOptionPane.

 
 //Instrucciones
 -Abrir proyecto en IntelliJ IDEA
 -Abrir clase "Main" que se encunta en el paquete "App"
 -Ejecutar el programa presionando el boton "Run" o con click derecho sobre main y luego en "Run ´main.main ()´"
 -Aparecerá un menú grafico con las opciones:
 °Agregar guía turístico.
 °Agregar vehículo.
 °Mostrar entidades.
 °Salir.
 -Debe ingresar los datos solicitados dependiendo la opción que eligió.


