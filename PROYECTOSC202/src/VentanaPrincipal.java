
import javax.swing.JOptionPane;
import gestorrecreacion.RegistroReservas;
import gestorrecreacion.GestorRecreacion;
import gestorrecreacion.PanelRecreacion;
import gestorrecreacion.PanelResumen;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author tomas
 */

public class VentanaPrincipal {
    public void mostrarVentana(){
        PanelEmpleados panel = new PanelEmpleados();
        RegistroReservas registro = new RegistroReservas();
        GestorRecreacion gestor = new GestorRecreacion(registro);
        PanelRecreacion recreacion = new PanelRecreacion(gestor);
        PanelResumen resumen = new PanelResumen(gestor);
        Historial historial = new Historial(registro);
        PanelHistorial panelHistorial = new PanelHistorial(historial);
        // parte 3: salas y cubiculos, usan los empleados y el mismo registro del historial
        GestorSalas gestorSalas = new GestorSalas(panel.gestor, registro);
        PanelSalas panelSalas = new PanelSalas(gestorSalas);
        GestorCubiculos gestorCubiculos = new GestorCubiculos(panel.gestor, registro);
        PanelCubiculos panelCubiculos = new PanelCubiculos(gestorCubiculos);
        // parte 2: parqueo y auditorio
        Parqueo parqueo = new Parqueo(registro, panel.gestor);
        PanelParqueo panelParqueo = new PanelParqueo(parqueo);
        Auditorio auditorio = new Auditorio(registro, panel.gestor);
        PanelAuditorio panelAuditorio = new PanelAuditorio(auditorio);
        int opcion=0;
        String opciont="";
        do{
            opciont = JOptionPane.showInputDialog(""
                    + "---SISTEMA-DE-GESTION---\n"
                    + "1.-GESTION DE EMPLEADOS-\n"
                    + "2.-------HISTORIAL------\n"
                    + "3.------RECREACION------\n"
                    + "4.--------RESUMEN-------\n"
                    + "5.---SALAS DE REUNION---\n"
                    + "6.-------CUBICULOS------\n"
                    + "7.--------PARQUEO-------\n"
                    + "8.-------AUDITORIO------\n"
                    + "9.--------SALIR---------\n");
            if(opciont==null){
                opcion =9;
            }else{
                if (!gestor.esNumero(opciont)) {
                    JOptionPane.showMessageDialog(null, "Opcion incorrecta");
                    opciont = "0";
                }
                opcion=Integer.parseInt(opciont);
                if(opcion==1){
                    panel.mostrarMenu();
                }else if (opcion==2){
                    panelHistorial.mostrar();
                } else if (opcion==3){
                    recreacion.mostrar();
                } else if (opcion==4){
                    resumen.mostrar();
                } else if (opcion==5){
                    panelSalas.mostrarMenu();
                } else if (opcion==6){
                    panelCubiculos.mostrarMenu();
                } else if (opcion==7){
                    panelParqueo.mostrar();
                } else if (opcion==8){
                    panelAuditorio.mostrar();
                } else if (opcion!=9 && opcion!=0){
                    JOptionPane.showMessageDialog(null,"opcion incorrecta ");
                }
            }
        }while (opcion!=9);
        JOptionPane.showMessageDialog(null,"programa finalizado");
        }
    }
