public class GestorEmpleados {
    private Empleado[] empleados = new Empleado[0];

    // Punto 5: empleados precargados al crear el gestor.
    public GestorEmpleados() {
        precargarEmpleados();
    }

    private void precargarEmpleados() {
        Empleado empleado1 = new Empleado();
        empleado1.id = "101";
        empleado1.nombre = "Ana Mora";
        empleado1.puesto = "Administracion";
        agregarEmpleado(empleado1);

        Empleado empleado2 = new Empleado();
        empleado2.id = "102";
        empleado2.nombre = "Luis Rojas";
        empleado2.puesto = "Recepcion";
        agregarEmpleado(empleado2);

        Empleado empleado3 = new Empleado();
        empleado3.id = "103";
        empleado3.nombre = "Maria Solis";
        empleado3.puesto = "Mantenimiento";
        agregarEmpleado(empleado3);
    }

    // Puntos 9 y 10: buscar por ID y devolver el nombre.
    public String buscarNombrePorID(String id) {
        for (int i = 0; i < empleados.length; i++) {
            if (empleados[i].id.equals(id)) {
                return empleados[i].nombre;
            }
        }
        return "EMPLEADO NO ENCONTRADO";
    }

    public int getCantidad() {
        return empleados.length;
    }

    public void agregarEmpleado(Empleado empleado) {
        Empleado[] nuevo = new Empleado[empleados.length + 1];
        for (int i = 0; i < empleados.length; i++) {
            nuevo[i] = empleados[i];
        }
        nuevo[empleados.length] = empleado;
        empleados = nuevo;
    }

    public boolean espacioValido(int espacio) {
        return espacio >= 1 && espacio <= empleados.length;
    }

    public String consultarEmpleado(int espacio) {
        if (espacioValido(espacio)) {
            Empleado empleado = empleados[espacio - 1];
            return "Identificacion: " + empleado.id + "\nNombre: " + empleado.nombre
                    + "\nPuesto: " + empleado.puesto;
        }
        return "EMPLEADO NO ENCONTRADO";
    }

    public void eliminarEmpleado(int espacio) {
        if (espacioValido(espacio)) {
            Empleado[] nuevo = new Empleado[empleados.length - 1];
            int posicion = 0;
            for (int i = 0; i < empleados.length; i++) {
                if (i != espacio - 1) {
                    nuevo[posicion] = empleados[i];
                    posicion++;
                }
            }
            empleados = nuevo;
        }
    }

    public void modificarEmpleado(int espacio, Empleado empleado) {
        if (espacioValido(espacio)) {
            empleados[espacio - 1] = empleado;
        }
    }

    public String listarEmpleados() {
        String resultado = "";
        for (int i = 0; i < empleados.length; i++) {
            resultado += (i + 1) + ". " + empleados[i].nombre + "\n";
        }
        return resultado;
    }
}
