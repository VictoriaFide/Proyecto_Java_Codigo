/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import gestorrecreacion.RegistroReservas;
import gestorrecreacion.Reserva;

/**
 *
 * @author carla
 */
public class GestorSalas {

    // arreglo de objetos, cada posicion es una sala
    private SalaReunion salas[];
    // esto es para buscar el nombre del empleado con su ID
    private GestorEmpleados empleados;
    // esto es para que cada reserva salga en el historial
    private RegistroReservas registro;

    // constructor, aqui se precargan 4 salas, una de cada tamano (5, 10, 15 y 20)
    public GestorSalas(GestorEmpleados empleados, RegistroReservas registro) {
        this.empleados = empleados;
        this.registro = registro;
        salas = new SalaReunion[4];
        salas[0] = new SalaReunion(1, 5);
        salas[1] = new SalaReunion(2, 10);
        salas[2] = new SalaReunion(3, 15);
        salas[3] = new SalaReunion(4, 20);
    }

    // devuelve cuantas salas hay
    public int getCantidad() {
        return salas.length;
    }

    // esto revisa que el numero de sala exista, o sea que este entre 1 y la cantidad de salas
    private boolean salaValida(int numero) {
        return numero >= 1 && numero <= salas.length;
    }

    // esto revisa que la capacidad sea 5, 10, 15 o 20
    public boolean capacidadValida(int capacidad) {
        return capacidad == 5 || capacidad == 10 || capacidad == 15 || capacidad == 20;
    }

    // muestra todas las salas, si esta reservada sale el nombre del empleado y no el ID
    public String mostrarSalas() {
        String resultado = "SALAS DE REUNIONES\n";
        // se recorre todo el arreglo y se va juntando el texto
        for (int i = 0; i < salas.length; i++) {
            resultado += salas[i].toString() + ": ";
            if (salas[i].estaLibre()) {
                resultado += "Libre";
            } else {
                // aqui se busca el nombre con el ID que tiene guardado la sala
                resultado += "Reservada por " + empleados.buscarNombrePorID(salas[i].getIdEmpleado());
            }
            resultado += "\n";
        }
        return resultado;
    }

    // reserva una sala y se guarda el ID del empleado
    public String reservarSala(int numero, String idEmpleado) {
        // primero se revisa que la sala exista
        if (!salaValida(numero)) {
            return "La sala " + numero + " no existe.";
        }
        // luego que el empleado exista, si no existe el metodo de Tomas devuelve "EMPLEADO NO ENCONTRADO"
        String nombre = empleados.buscarNombrePorID(idEmpleado);
        if (nombre.equals("EMPLEADO NO ENCONTRADO")) {
            return "No existe un empleado con la identificacion " + idEmpleado + ".";
        }
        // y que la sala no este ocupada
        if (!salas[numero - 1].estaLibre()) {
            return "La sala " + numero + " ya esta reservada.";
        }
        // si todo esta bien se guarda el ID y se manda al historial
        salas[numero - 1].setIdEmpleado(idEmpleado);
        registro.agregarReserva(new Reserva(nombre, "Sala de reuniones", numero));
        return "Sala " + numero + " reservada para " + nombre + ".";
    }

    // libera la sala, o sea se le borra el ID y queda libre otra vez
    public String liberarSala(int numero) {
        if (!salaValida(numero)) {
            return "La sala " + numero + " no existe.";
        }
        if (salas[numero - 1].estaLibre()) {
            return "La sala " + numero + " ya estaba libre.";
        }
        salas[numero - 1].setIdEmpleado("");
        return "Sala " + numero + " liberada.";
    }

    // esto es para modificar la distribucion, se le cambia el tamano a una sala
    public String cambiarCapacidad(int numero, int capacidad) {
        if (!salaValida(numero)) {
            return "La sala " + numero + " no existe.";
        }
        if (!capacidadValida(capacidad)) {
            return "La capacidad debe ser 5, 10, 15 o 20.";
        }
        // no se deja cambiar si alguien ya la tiene reservada
        if (!salas[numero - 1].estaLibre()) {
            return "No se puede modificar una sala reservada.";
        }
        salas[numero - 1].setCapacidad(capacidad);
        return "La sala " + numero + " ahora es de " + capacidad + " espacios.";
    }

    // tambien para la distribucion, agrega una sala nueva al final
    public String agregarSala(int capacidad) {
        if (!capacidadValida(capacidad)) {
            return "La capacidad debe ser 5, 10, 15 o 20.";
        }
        // se hace un arreglo nuevo con un espacio mas y se pasan las salas que ya habia
        SalaReunion nuevo[] = new SalaReunion[salas.length + 1];
        for (int i = 0; i < salas.length; i++) {
            nuevo[i] = salas[i];
        }
        // en el ultimo espacio va la sala nueva
        nuevo[salas.length] = new SalaReunion(salas.length + 1, capacidad);
        salas = nuevo;
        return "Se agrego la sala " + salas.length + " de " + capacidad + " espacios.";
    }

    // tambien para la distribucion, elimina una sala, solo si esta libre
    public String eliminarSala(int numero) {
        if (!salaValida(numero)) {
            return "La sala " + numero + " no existe.";
        }

        if (!salas[numero - 1].estaLibre()) {
            return "No se puede eliminar una sala reservada.";
        }
        // se hace un arreglo con un espacio menos y se pasan todas menos la que se borra
        SalaReunion nuevo[] = new SalaReunion[salas.length - 1];
        int posicion = 0;
        for (int i = 0; i < salas.length; i++) {
            if (i != numero - 1) {
                nuevo[posicion] = salas[i];
                nuevo[posicion].setNumero(posicion + 1); // aqui se vuelven a numerar
                posicion++;
            }
        }
        salas = nuevo;
        return "Sala eliminada. Las salas se volvieron a numerar.";
    }
}
