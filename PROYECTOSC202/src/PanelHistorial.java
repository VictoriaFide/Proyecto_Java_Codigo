import javax.swing.JOptionPane;

public class PanelHistorial {
    private Historial historial;

    public PanelHistorial(Historial historial) {
        this.historial = historial;
    }

    public void mostrar() {
        JOptionPane.showMessageDialog(null, historial.consultarHistorial());
    }
}
