import gestorrecreacion.RegistroReservas;

public class Historial {
    private RegistroReservas registro;

    public Historial(RegistroReservas registro) {
        this.registro = registro;
    }

    public String consultarHistorial() {
        if (registro.getCantidad() == 0) {
            return "Todavia no hay reservas registradas.";
        }
        return "HISTORIAL DE RESERVAS\n" + registro.getListado()
                + "\nTotal de reservas: " + registro.getCantidad();
    }
}
