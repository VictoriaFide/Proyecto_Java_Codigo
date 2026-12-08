/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.JOptionPane;
/**
 *
 * @author carla
 */
public class PanelCubiculos {
    
    // el gestor es el que hace todo, el panel solo pide y muestra
    private GestorCubiculos gestor;

    public PanelCubiculos(GestorCubiculos gestor) {
        this.gestor = gestor;
    }

// el menu se repite hasta que pongan el 7 para volver
    public void mostrarMenu() {
        int opcion = 0;
        do {
            opcion = leerNumero("---CUBICULOS INSONORIZADOS---\n"
                    + "1. VER CUADRICULA\n"
                    + "2. VER RESERVAS\n"
                    + "3. RESERVAR TURNO\n"
                    + "4. LIBERAR TURNO\n"
                    + "5. AGREGAR CUBICULO\n"
                    + "6. ELIMINAR CUBICULO\n"
                    + "7. VOLVER");
// segun el numero que pongan se va a cada opcion
            switch (opcion) {
                case -1: // si le dan cancelar se vuelve al menu principal
                    opcion = 7;
                    break;
                case 1: // ver la matriz con L y X
                    JOptionPane.showMessageDialog(null, gestor.mostrarCuadricula());
                    break;
                case 2: // ver quien reservo y a que hora
                    JOptionPane.showMessageDialog(null, gestor.listarReservas());
                    break;
                case 3: // reservar un turno
                    reservar();
                    break;
                case 4: // liberar un turno
                    liberar();
                    break;
                case 5: // agregar un cubiculo
                    JOptionPane.showMessageDialog(null, gestor.agregarCubiculo());
                    break;
                case 6: // eliminar un cubiculo
                    eliminar();
                    break;
                case 7: // volver
                    break;
                default: // si ponen un numero que no esta
                    JOptionPane.showMessageDialog(null, "Opcion incorrecta");
            }
        } while (opcion != 7);
    }

// esto pide un numero, si le dan cancelar devuelve -1
    private int leerNumero(String mensaje) {
        String lectura = JOptionPane.showInputDialog(mensaje);
        if (lectura == null) {
            return -1;
        }
        return Integer.parseInt(lectura);
    }

// pide el cubiculo, el turno y el ID, y el gestor hace la reserva
    private void reservar() {
        int cubiculo = leerNumero(gestor.mostrarCuadricula() + "\nDigite el numero de cubiculo (1 al "
                + gestor.getCantidad() + ")");
        if (cubiculo == -1) {
            return;
        }
        int turno = leerNumero(gestor.mostrarTurnos() + "Digite el numero de turno");
        if (turno == -1) {
            return;
        }
        String id = JOptionPane.showInputDialog("Digite la identificacion del empleado");
        if (id == null) {
            return;
        }
        JOptionPane.showMessageDialog(null, gestor.reservar(cubiculo, turno, id));
    }

// pide el cubiculo y el turno que se va a liberar
    private void liberar() {
        int cubiculo = leerNumero(gestor.listarReservas() + "\nDigite el numero de cubiculo");
        if (cubiculo == -1) {
            return;
        }
        int turno = leerNumero(gestor.mostrarTurnos() + "Digite el numero de turno a liberar");
        if (turno == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, gestor.liberar(cubiculo, turno));
    }

// pide el cubiculo que se va a eliminar
    private void eliminar() {
        int cubiculo = leerNumero(gestor.mostrarCuadricula() + "\nDigite el cubiculo a eliminar");
        if (cubiculo == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, gestor.eliminarCubiculo(cubiculo));
    }
}
