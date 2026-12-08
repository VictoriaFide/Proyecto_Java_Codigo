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
public class GestorCubiculos {

    // matriz: las filas son los cubiculos y las columnas los turnos de 1 hora
    // cada espacio tiene "" si esta libre o el ID del empleado si ya lo reservaron
    private String cubiculos[][];
    // los turnos van de 9 a.m. a 6 p.m., de hora en hora
    private String turnos[] = {"9-10", "10-11", "11-12", "12-1", "1-2", "2-3", "3-4", "4-5", "5-6"};
    // para buscar el nombre con el ID
    private GestorEmpleados empleados;
    // para que las reservas salgan en el historial
    private RegistroReservas registro;

    // constructor: se crean 5 cubiculos y todos los turnos empiezan libres
    public GestorCubiculos(GestorEmpleados empleados, RegistroReservas registro) {
        this.empleados = empleados;
        this.registro = registro;
        cubiculos = new String[5][turnos.length];
        // se llena toda la matriz con "" para que no quede en null, como en la clase 8
        for (int i = 0; i < cubiculos.length; i++) {
            for (int j = 0; j < cubiculos[i].length; j++) {
                cubiculos[i][j] = "";
            }
        }
    }

    // devuelve cuantos cubiculos hay
    public int getCantidad() {
        return cubiculos.length;
    }

    // revisa que el cubiculo exista
    private boolean cubiculoValido(int cubiculo) {
        return cubiculo >= 1 && cubiculo <= cubiculos.length;
    }

// revisa que el turno exista
    private boolean turnoValido(int turno) {
        return turno >= 1 && turno <= turnos.length;
    }

// muestra la lista de turnos para que el usuario escoja uno
    public String mostrarTurnos() {
        String resultado = "TURNOS\n";
        for (int i = 0; i < turnos.length; i++) {
            resultado += (i + 1) + ". " + turnos[i] + "\n";
        }
        return resultado;
    }

// muestra la matriz como cuadricula: L es libre y X es reservado
    public String mostrarCuadricula() {
        String resultado = "CUBICULOS (L = libre, X = reservado)\n";
// primero la fila de arriba con las horas
        resultado += "Turno:       ";
        for (int j = 0; j < turnos.length; j++) {
            resultado += "| " + turnos[j] + " ";
        }
        resultado += "|\n";
// luego cada cubiculo con sus turnos
        for (int i = 0; i < cubiculos.length; i++) {
            resultado += "Cubiculo " + (i + 1) + ": ";
            for (int j = 0; j < cubiculos[i].length; j++) {
                if (cubiculos[i][j].equals("")) {
                    resultado += "|  L  ";
                } else {
                    resultado += "|  X  ";
                }
            }
            resultado += "|\n";
        }
        return resultado;
    }

// lista solo los turnos reservados, con el nombre del empleado y no el ID
    public String listarReservas() {
        String resultado = "RESERVAS DE CUBICULOS\n";
        int cantidad = 0;  // contador para saber si hay reservas
        for (int i = 0; i < cubiculos.length; i++) {
            for (int j = 0; j < cubiculos[i].length; j++) {
                if (!cubiculos[i][j].equals("")) {
                    resultado += "Cubiculo " + (i + 1) + " de " + turnos[j] + ": "
                            + empleados.buscarNombrePorID(cubiculos[i][j]) + "\n";
                    cantidad++;
                }
            }
        }
        if (cantidad == 0) {
            resultado += "No hay reservas.";
        }
        return resultado;
    }

// reserva un turno, o sea se bloquea esa hora y se guarda el ID del empleado
    public String reservar(int cubiculo, int turno, String idEmpleado) {
        if (!cubiculoValido(cubiculo)) {
            return "El cubiculo " + cubiculo + " no existe.";
        }
        if (!turnoValido(turno)) {
            return "El turno " + turno + " no existe.";
        }
// se revisa que el empleado exista
        String nombre = empleados.buscarNombrePorID(idEmpleado);
        if (nombre.equals("EMPLEADO NO ENCONTRADO")) {
            return "No existe un empleado con la identificacion " + idEmpleado + ".";
        }
// y que esa hora no este ocupada
        if (!cubiculos[cubiculo - 1][turno - 1].equals("")) {
            return "Ese turno ya esta reservado.";
        }
// si todo esta bien se guarda el ID y se manda al historial
        cubiculos[cubiculo - 1][turno - 1] = idEmpleado;
        registro.agregarReserva(new Reserva(nombre, "Cubiculo (" + turnos[turno - 1] + ")", cubiculo));
        return "Cubiculo " + cubiculo + " reservado de " + turnos[turno - 1] + " para " + nombre + ".";
    }

// libera un turno, o sea se vuelve a poner "" en ese espacio
    public String liberar(int cubiculo, int turno) {
        if (!cubiculoValido(cubiculo) || !turnoValido(turno)) {
            return "Cubiculo o turno no valido.";
        }
        if (cubiculos[cubiculo - 1][turno - 1].equals("")) {
            return "Ese turno ya estaba libre.";
        }
        cubiculos[cubiculo - 1][turno - 1] = "";
        return "Turno liberado.";
    }

// para modificar la distribucion: agrega un cubiculo, o sea una fila mas en la matriz
    public String agregarCubiculo() {
// se hace una matriz nueva con una fila mas
        String nueva[][] = new String[cubiculos.length + 1][turnos.length];
        for (int i = 0; i < nueva.length; i++) {
            for (int j = 0; j < nueva[i].length; j++) {
                if (i < cubiculos.length) {
                    nueva[i][j] = cubiculos[i][j]; // se copian los que ya habia
                } else {
                    nueva[i][j] = "";              // el nuevo empieza libre
                }
            }
        }
        cubiculos = nueva;
        return "Se agrego el cubiculo " + cubiculos.length + ".";
    }

// para modificar la distribucion: elimina un cubiculo, solo si no tiene reservas
    public String eliminarCubiculo(int cubiculo) {
        if (!cubiculoValido(cubiculo)) {
            return "El cubiculo " + cubiculo + " no existe.";
        }
// se revisa que ningun turno de ese cubiculo este reservado
        for (int j = 0; j < turnos.length; j++) {
            if (!cubiculos[cubiculo - 1][j].equals("")) {
                return "No se puede eliminar un cubiculo con reservas.";
            }
        }
// se hace una matriz con una fila menos y se pasan todos menos el que se borra
        String nueva[][] = new String[cubiculos.length - 1][turnos.length];
        int posicion = 0;
        for (int i = 0; i < cubiculos.length; i++) {
            if (i != cubiculo - 1) {
                for (int j = 0; j < turnos.length; j++) {
                    nueva[posicion][j] = cubiculos[i][j];
                }
                posicion++;
            }
        }
        cubiculos = nueva;
        return "Cubiculo eliminado. Los cubiculos se volvieron a numerar.";
    }
}
