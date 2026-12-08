import gestorrecreacion.RegistroReservas;
import gestorrecreacion.Reserva;

public class Parqueo {

    // Cada nivel es una matriz: las filas son las letras (A, B, C...) y las columnas los números.
    // null = espacio libre, si no, guarda el ID del empleado que lo ocupa.
    private String[][] s1 = new String[4][5];   // S1: 4 filas x 5 columnas
    private String[][] s2 = new String[5][5];   // S2: 5 filas x 5 columnas
    private String[][] s3 = new String[6][5];   // S3: 6 filas x 5 columnas

    private String[] letras = {"A", "B", "C", "D", "E", "F"};   // nombres de las filas
    private int discapacitados = 3;             // espacios para discapacitados por piso (ultima fila, columnas 1 a 3)
    private RegistroReservas registro;
    private GestorEmpleados gestorEmpleados;

    public Parqueo(RegistroReservas registro, GestorEmpleados gestorEmpleados) {
        this.registro = registro;
        this.gestorEmpleados = gestorEmpleados;
    }

    public boolean esNumero(String texto) {
        if (texto == null || texto.length() == 0 || texto.length() > 3) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    // devuelve la matriz del nivel, o null si el nivel no existe
    private String[][] obtenerNivel(int nivel) {
        if (nivel == 1) {
            return s1;
        } else if (nivel == 2) {
            return s2;
        } else if (nivel == 3) {
            return s3;
        }
        return null;
    }

    // devuelve la posición de la fila en la matriz (A = 0, B = 1...), o -1 si no existe
    private int buscarFila(String fila) {
        for (int i = 0; i < letras.length; i++) {
            if (letras[i].equals(fila)) {
                return i;
            }
        }
        return -1;
    }

    // los de discapacitados van en la ultima fila de cada nivel, columnas 1 a 3
    private boolean esDiscapacitado(String[][] matriz, int fila, int columna) {
        return fila == matriz.length - 1 && columna < discapacitados;
    }

    // el espacio de directores va en la fila A, columna 2
    private boolean esDirector(int fila, int columna) {
        return fila == 0 && columna == 1;
    }

    // revisa nivel, fila y columna; devuelve "" si todo está bien o el mensaje de error
    private String validarEspacio(int nivel, String fila, int columna) {
        String[][] matriz = obtenerNivel(nivel);
        if (matriz == null) {
            return "El nivel S" + nivel + " no existe. Hay niveles de S1 a S3.";
        }
        int f = buscarFila(fila);
        if (f < 0 || f >= matriz.length) {
            return "La fila " + fila + " no existe en S" + nivel + ". Hay filas de la A a la "
                    + letras[matriz.length - 1] + ".";
        }
        if (columna < 1 || columna > matriz[0].length) {
            return "La columna " + columna + " no existe. Hay columnas de la 1 a la " + matriz[0].length + ".";
        }
        return "";
    }

    public String ocuparEspacio(int nivel, String fila, int columna, String id) {
        String error = validarEspacio(nivel, fila, columna);
        if (!error.equals("")) {
            return error;
        }
        String nombre = gestorEmpleados.buscarNombrePorID(id);
        if (nombre.equals("EMPLEADO NO ENCONTRADO")) {
            return "No existe un empleado con la identificación " + id + ".";
        }
        String[][] matriz = obtenerNivel(nivel);
        int f = buscarFila(fila);
        if (matriz[f][columna - 1] != null) {
            return "El espacio S" + nivel + "-" + fila + columna + " ya está ocupado.";
        }
        matriz[f][columna - 1] = id;
        registro.agregarReserva(new Reserva(nombre, "Parqueo S" + nivel + " fila " + fila + " espacio", columna));
        return "Espacio S" + nivel + "-" + fila + columna + " ocupado por " + nombre + ".";
    }

    public String liberarEspacio(int nivel, String fila, int columna) {
        String error = validarEspacio(nivel, fila, columna);
        if (!error.equals("")) {
            return error;
        }
        String[][] matriz = obtenerNivel(nivel);
        int f = buscarFila(fila);
        if (matriz[f][columna - 1] == null) {
            return "El espacio S" + nivel + "-" + fila + columna + " ya estaba libre.";
        }
        String nombre = gestorEmpleados.buscarNombrePorID(matriz[f][columna - 1]);
        matriz[f][columna - 1] = null;
        return "Espacio S" + nivel + "-" + fila + columna + " liberado (lo ocupaba " + nombre + ").";
    }

    public String consultarEspacio(int nivel, String fila, int columna) {
        String error = validarEspacio(nivel, fila, columna);
        if (!error.equals("")) {
            return error;
        }
        String[][] matriz = obtenerNivel(nivel);
        int f = buscarFila(fila);
        if (matriz[f][columna - 1] == null) {
            return "El espacio S" + nivel + "-" + fila + columna + " está libre.";
        }
        String nombre = gestorEmpleados.buscarNombrePorID(matriz[f][columna - 1]);
        return "El espacio S" + nivel + "-" + fila + columna + " está ocupado por " + nombre
                + " (ID: " + matriz[f][columna - 1] + ").";
    }

    public String getLeyenda() {
        return "LEYENDA:  P = Espacio ocupado | O = Espacio libre | D = Reservado para directores | E = Discapacitados";
    }

    public String mostrarNivel(int nivel) {
        String[][] matriz = obtenerNivel(nivel);
        String texto = "NIVEL S" + nivel + "\n   ";
        for (int c = 0; c < matriz[0].length; c++) {
            texto += " " + (c + 1);
        }
        texto += "\n";
        for (int f = 0; f < matriz.length; f++) {
            texto += letras[f] + "   ";
            for (int c = 0; c < matriz[f].length; c++) {
                String letra;
                if (matriz[f][c] != null) {
                    letra = "P";                       // ocupado
                } else if (esDiscapacitado(matriz, f, c)) {
                    letra = "E";                       // libre de discapacitados
                } else if (esDirector(f, c)) {
                    letra = "D";                       // libre de directores
                } else {
                    letra = "O";                       // libre normal
                }
                texto += letra + " ";
            }
            texto += "\n";
        }
        return texto;
    }

    public String mostrarParqueo() {
        return mostrarNivel(1) + "\n" + mostrarNivel(2) + "\n" + mostrarNivel(3) + "\n" + getLeyenda();
    }
}
