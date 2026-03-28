package iot.main;

import iot.model.GestionIoT;
import iot.view.DashboardIoT;
import iot.controller.IoTController;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GestionIoT model = new GestionIoT();
            DashboardIoT view = new DashboardIoT(model);
            IoTController controller = new IoTController(model, view);
            
            // 1. Charger la configuration globale (Excel/CSV)
            controller.chargerConfiguration();
            
            // 2. Charger la liste des appareils (JSON avec GSON)
            controller.chargerDonneesInitiales(); 
            
            view.setVisible(true);
        });
    }
}