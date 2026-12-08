/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carla
 */
public class SalaReunion {

    // los datos son private, entonces solo se tocan con los get y set
    private int numero;         // el numero de la sala
    private int capacidad;      // cuantos espacios tiene: 5, 10, 15 o 20
    private String idEmpleado;  // si esta vacio "" es que esta libre, si no aqui va el ID de quien la reservo

    // constructor, aqui se crea la sala y siempre empieza libre
    public SalaReunion(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.idEmpleado = "";
    }

    // esto es para saber si la sala esta libre, devuelve true si no tiene ID guardado
    public boolean estaLibre() {
        return idEmpleado.equals("");
    }

    // Getters Y Setters
    // get es para leer el dato y set es para cambiarlo
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    //  Fin Getters Y Setters 
    // el toString junta los datos de la sala en un texto
    @Override
    public String toString() {
        return "Sala " + numero + " (" + capacidad + " espacios)";
    }
}
