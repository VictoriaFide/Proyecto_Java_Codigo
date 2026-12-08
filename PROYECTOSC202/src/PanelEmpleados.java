import javax.swing.JOptionPane;

public class PanelEmpleados {
    public GestorEmpleados gestor;

    public PanelEmpleados() {
        this.gestor = new GestorEmpleados();
    }

    public void mostrarMenu() {
        int opcion = 0;
        while (opcion != 5) {
            String lectura = JOptionPane.showInputDialog("---GESTION DE EMPLEADOS---\n"
                    + "1. AGREGAR EMPLEADO\n2. CONSULTAR EMPLEADO\n"
                    + "3. ELIMINAR EMPLEADO\n4. MODIFICAR EMPLEADO\n5. SALIR\n6. BUSCAR NOMBRE POR ID\n"
                    + "Total de empleados: " + gestor.getCantidad());
            if (lectura == null) {
                opcion = 5;
            } else if (lectura.compareTo("1") == 0) {
                agregarEmpleado();
            } else if (lectura.compareTo("2") == 0) {
                consultarEmpleado();
            } else if (lectura.compareTo("3") == 0) {
                eliminarEmpleado();
            } else if (lectura.compareTo("4") == 0) {
                modificarEmpleado();
            } else if (lectura.compareTo("6") == 0) {
                buscarNombrePorID();
            } else if (lectura.compareTo("5") == 0) {
                opcion = 5;
            } else {
                JOptionPane.showMessageDialog(null, "Opcion incorrecta");
            }
        }
    }

    private Empleado leerEmpleado() {
        Empleado empleado = new Empleado();
        empleado.id = JOptionPane.showInputDialog("Digite la identificacion");
        if (empleado.id == null) return null;
        empleado.nombre = JOptionPane.showInputDialog("Digite el nombre");
        if (empleado.nombre == null) return null;
        empleado.puesto = JOptionPane.showInputDialog("Digite el puesto");
        if (empleado.puesto == null) return null;
        return empleado;
    }

    private int seleccionarEmpleado() {
        if (gestor.getCantidad() == 0) {
            JOptionPane.showMessageDialog(null, "No hay empleados registrados");
            return 0;
        }
        String lectura = JOptionPane.showInputDialog(gestor.listarEmpleados()
                + "Digite el espacio del empleado");
        if (lectura == null) return 0;
        for (int i = 1; i <= gestor.getCantidad(); i++) {
            if (lectura.compareTo("" + i) == 0) return i;
        }
        JOptionPane.showMessageDialog(null, "EMPLEADO NO ENCONTRADO");
        return 0;
    }

    public void buscarNombrePorID() {
        String id = JOptionPane.showInputDialog("Digite la identificacion del empleado");
        if (id != null) {
            JOptionPane.showMessageDialog(null, gestor.buscarNombrePorID(id));
        }
    }

    public void agregarEmpleado() {
        Empleado empleado = leerEmpleado();
        if (empleado != null) {
            gestor.agregarEmpleado(empleado);
            JOptionPane.showMessageDialog(null, "Empleado agregado correctamente");
        }
    }

    public void consultarEmpleado() {
        int espacio = seleccionarEmpleado();
        if (espacio != 0) JOptionPane.showMessageDialog(null, gestor.consultarEmpleado(espacio));
    }

    public void eliminarEmpleado() {
        int espacio = seleccionarEmpleado();
        if (espacio != 0) {
            gestor.eliminarEmpleado(espacio);
            JOptionPane.showMessageDialog(null, "Empleado eliminado correctamente");
        }
    }

    public void modificarEmpleado() {
        int espacio = seleccionarEmpleado();
        if (espacio != 0) {
            Empleado empleado = leerEmpleado();
            if (empleado != null) {
                gestor.modificarEmpleado(espacio, empleado);
                JOptionPane.showMessageDialog(null, "Empleado modificado correctamente");
            }
        }
    }
}
