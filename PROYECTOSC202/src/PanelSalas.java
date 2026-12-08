/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.JOptionPane;

/**
 *
 * @author carla
 */
public class PanelSalas {

    // el gestor es el que hace todo, el panel solo pide y muestra
    private GestorSalas gestor;

    public PanelSalas(GestorSalas gestor) {
        this.gestor = gestor;
    }

    // el menu se repite hasta que pongan el 7 para volver
    public void mostrarMenu() {
        int opcion = 0;
        do {
            opcion = leerNumero("---SALAS DE REUNIONES---\n"
                    + "1. VER SALAS\n"
                    + "2. RESERVAR SALA\n"
                    + "3. LIBERAR SALA\n"
                    + "4. CAMBIAR CAPACIDAD DE UNA SALA\n"
                    + "5. AGREGAR SALA\n"
                    + "6. ELIMINAR SALA\n"
                    + "7. VOLVER");
            // segun el numero que pongan se va a cada opcion
            switch (opcion) {
                case -1: // si le dan cancelar se vuelve al menu principal
                    opcion = 7;
                    break;
                case 1: // ver todas las salas
                    JOptionPane.showMessageDialog(null, gestor.mostrarSalas());
                    break;
                case 2: // reservar una sala
                    reservar();
                    break;
                case 3: // liberar una sala
                    liberar();
                    break;
                case 4: // cambiarle el tamano a una sala
                    cambiarCapacidad();
                    break;
                case 5: // agregar una sala nueva
                    agregar();
                    break;
                case 6: // eliminar una sala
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

    // pide la sala y el ID del empleado, y el gestor hace la reserva
    private void reservar() {
        int numero = leerNumero(gestor.mostrarSalas() + "\nDigite el numero de sala a reservar");
        if (numero == -1) {
            return;
        }
        String id = JOptionPane.showInputDialog("Digite la identificacion del empleado");
        if (id == null) {
            return;
        }
        JOptionPane.showMessageDialog(null, gestor.reservarSala(numero, id));
    }

    // pide la sala que se va a liberar
    private void liberar() {
        int numero = leerNumero(gestor.mostrarSalas() + "\nDigite el numero de sala a liberar");
        if (numero == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, gestor.liberarSala(numero));
    }

    // pide la sala y el tamano nuevo
    private void cambiarCapacidad() {
        int numero = leerNumero(gestor.mostrarSalas() + "\nDigite el numero de sala a modificar");
        if (numero == -1) {
            return;
        }
        int capacidad = leerNumero("Digite la nueva capacidad (5, 10, 15 o 20)");
        if (capacidad == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, gestor.cambiarCapacidad(numero, capacidad));
    }

    // pide el tamano de la sala nueva
    private void agregar() {
        int capacidad = leerNumero("Digite la capacidad de la nueva sala (5, 10, 15 o 20)");
        if (capacidad == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, gestor.agregarSala(capacidad));
    }

    // pide la sala que se va a eliminar
    private void eliminar() {
        int numero = leerNumero(gestor.mostrarSalas() + "\nDigite el numero de sala a eliminar");
        if (numero == -1) {
            return;
        }
        JOptionPane.showMessageDialog(null, gestor.eliminarSala(numero));
    }
}
