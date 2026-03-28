package iot.view;

import iot.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.*;

public class DashboardIoT extends JFrame {
    private final GestionIoT gestion;
    private final AppareilTableModel tableModel;
    private final JTable table;
    
    // Composants pour l'onglet Accueil
    private final JLabel lblWelcome = new JLabel("Chargement du système...");
    private final JLabel lblSeuilTemp = new JLabel("Seuil Température : --");
    private final JLabel lblSeuilHum = new JLabel("Seuil Humidité : --");
    private final JLabel lblModeEco = new JLabel("Mode Économie : --");
    private final JLabel lblFrequence = new JLabel("Fréquence mesure : --");
    private final JLabel lblNbAppareils = new JLabel("Nombre d'appareils : 0");

    // Composants Appareils
    private final JTextField tfNomAjout = new JTextField(12);
    private final JComboBox<String> cbTypeAjout = new JComboBox<>(new String[]{
        "CapteurTemperature", "CapteurHumidite", "CapteurQualiteAir", "CapteurDebitEau",
        "ActionneurLumiere", "ActionneurVolet", "ActionneurVentilation", "CameraIP"
    });
    private final JButton btnAjouter = new JButton("Ajouter");
    private final JButton btnRefresh = new JButton("Rafraîchir tableau");
    private final JButton btnExporter = new JButton("Exporter (.txt)");
    private final JButton btnSupprimer = new JButton("Supprimer");

    // Composants Actions
    private final JTextField tfNomAction = new JTextField(12);
    private final JComboBox<String> cbTypeAction = new JComboBox<>(new String[]{
        "CapteurTemperature", "CapteurHumidite", "CapteurQualiteAir", "CapteurDebitEau",
        "ActionneurLumiere", "ActionneurVolet", "ActionneurVentilation", "CameraIP"
    });
    private final JButton btnConnecter = new JButton("Connecter");
    private final JButton btnDeconnecter = new JButton("Déconnecter");
    private final JButton btnMesurer = new JButton("Mesurer");
    
    private final JTextArea taResult = new JTextArea(8, 30);
    
    // Composants Historique
    private final JList<String> lstHistorique = new JList<>();
    private final JComboBox<String> cbSelectAppareil = new JComboBox<>();
    private final JButton btnClearHistory = new JButton("Effacer historique");

    // Composants Logs
    private final JTextArea taLogs = new JTextArea(15, 50);
    private final JButton btnRefreshLogs = new JButton("Rafraîchir logs");
    private final JButton btnClearLogs = new JButton("Effacer logs");

    private final JLabel statusBar = new JLabel("Prêt");

    public DashboardIoT(GestionIoT gestion) {
        super("Gestion Réseau IoT - MVC");
        this.gestion = gestion;
        this.tableModel = new AppareilTableModel(gestion);
        this.table = new JTable(tableModel);
        
        setupLayout();
        colorizeTable();
        updateHistoriqueAppareilList();
        updateLogsDisplay();
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }

    private void setupLayout() {
        JTabbedPane tabs = new JTabbedPane();
        
        // --- Onglet 1: Accueil (Dashboard) ---
        JPanel pHome = new JPanel();
        pHome.setLayout(new BoxLayout(pHome, BoxLayout.Y_AXIS));
        pHome.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        lblWelcome.setFont(new Font("Arial", Font.BOLD, 22));
        lblWelcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel pInfo = new JPanel(new GridLayout(6, 1, 10, 10));
        pInfo.setMaximumSize(new Dimension(500, 250));
        pInfo.add(lblSeuilTemp);
        pInfo.add(lblSeuilHum);
        pInfo.add(lblModeEco);
        pInfo.add(lblFrequence);
        pInfo.add(lblNbAppareils);
        pInfo.add(new JSeparator());

        pHome.add(lblWelcome);
        pHome.add(Box.createRigidArea(new Dimension(0, 40)));
        pHome.add(pInfo);

        // --- Onglet 2: Appareils ---
        JPanel pApp = new JPanel(new BorderLayout());
        JPanel formAjout = new JPanel();
        formAjout.add(new JLabel("Nom:")); formAjout.add(tfNomAjout);
        formAjout.add(new JLabel("Type:")); formAjout.add(cbTypeAjout);
        formAjout.add(btnAjouter);
        formAjout.add(btnSupprimer);
        formAjout.add(btnRefresh);
        formAjout.add(btnExporter);
        pApp.add(formAjout, BorderLayout.NORTH);
        pApp.add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Onglet 3: Actions ---
        JPanel pAct = new JPanel(new BorderLayout());
        JPanel formAct = new JPanel();
        formAct.add(new JLabel("Nom:")); formAct.add(tfNomAction);
        formAct.add(new JLabel("Type:")); formAct.add(cbTypeAction);
        formAct.add(btnConnecter); formAct.add(btnDeconnecter); formAct.add(btnMesurer);
        pAct.add(formAct, BorderLayout.NORTH);
        taResult.setEditable(false);
        pAct.add(new JScrollPane(taResult), BorderLayout.CENTER);

        // --- Onglet 4: Historique ---
        JPanel pHist = new JPanel(new BorderLayout());
        JPanel formHist = new JPanel();
        formHist.add(new JLabel("Sélectionner appareil:"));
        formHist.add(cbSelectAppareil);
        formHist.add(btnClearHistory);
        pHist.add(formHist, BorderLayout.NORTH);
        lstHistorique.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        pHist.add(new JScrollPane(lstHistorique), BorderLayout.CENTER);

        // --- Onglet 5: Logs Système ---
        JPanel pLogs = new JPanel(new BorderLayout());
        JPanel formLogs = new JPanel();
        formLogs.add(btnRefreshLogs);
        formLogs.add(btnClearLogs);
        pLogs.add(formLogs, BorderLayout.NORTH);
        taLogs.setEditable(false);
        taLogs.setFont(new Font("Monospaced", Font.PLAIN, 11));
        pLogs.add(new JScrollPane(taLogs), BorderLayout.CENTER);

        tabs.addTab("Accueil", pHome);
        tabs.addTab("Appareils", pApp);
        tabs.addTab("Actions", pAct);
        tabs.addTab("Historique", pHist);
        tabs.addTab("Logs Système", pLogs);

        add(tabs, BorderLayout.CENTER);
        add(statusBar, BorderLayout.SOUTH);
    }

    public void afficherConfiguration() {
        ConfigMaison config = gestion.getConfig();
        lblWelcome.setText("Bienvenue à : " + config.getNomMaison());
        lblSeuilTemp.setText("Seuil Température : " + config.getSeuilTemperature() + "°C");
        lblSeuilHum.setText("Seuil Humidité : " + config.getSeuilHumidite() + "%");
        lblModeEco.setText("Mode Économie : " + (config.isModeEconomie() ? "ACTIVÉ" : "DÉSACTIVÉ"));
        lblFrequence.setText("Fréquence mesure : " + config.getFrequenceMesure() + "s");
        updateNbAppareils();
    }

    public void updateNbAppareils() {
        int total = gestion.getAppareils().size();
        lblNbAppareils.setText("Nombre total d'appareils : " + total);
    }

    public void logResult(String message) {
        taResult.append(message + "\n");
        taResult.setCaretPosition(taResult.getDocument().getLength());
    }

    private void colorizeTable() {
        table.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, v, s, f, r, c);
                comp.setForeground("Oui".equals(v) ? new Color(0, 150, 0) : Color.RED);
                return comp;
            }
        });
    }

    public void updateHistoriqueAppareilList() {
        cbSelectAppareil.removeAllItems();
        for (AppareilConnecte a : gestion.getAppareils()) {
            cbSelectAppareil.addItem(a.getNom() + " (" + a.getType() + ")");
        }
    }

    public void displayHistorique(String appareilNom) {
        ArrayList<String> mesures = gestion.getHistorique().getHistorique(appareilNom);
        lstHistorique.setListData(mesures.toArray(new String[0]));
    }

    public void updateLogsDisplay() {
        taLogs.setText("");
        ArrayList<String> logs = gestion.getLogs().getDernierLogs(100);
        for (String log : logs) {
            taLogs.append(log + "\n");
        }
        taLogs.setCaretPosition(taLogs.getDocument().getLength());
    }

    // Getters
    public JButton getBtnAjouter() { return btnAjouter; }
    public JButton getBtnSupprimer() { return btnSupprimer; }
    public JButton getBtnRefresh() { return btnRefresh; }
    public JButton getBtnExporter() { return btnExporter; }
    public JButton getBtnConnecter() { return btnConnecter; }
    public JButton getBtnDeconnecter() { return btnDeconnecter; }
    public JButton getBtnMesurer() { return btnMesurer; }
    public JButton getBtnClearHistory() { return btnClearHistory; }
    public JButton getBtnRefreshLogs() { return btnRefreshLogs; }
    public JButton getBtnClearLogs() { return btnClearLogs; }
    public JComboBox<String> getCbSelectAppareil() { return cbSelectAppareil; }
    public JTextField getTfNomAjout() { return tfNomAjout; }
    public JComboBox<String> getCbTypeAjout() { return cbTypeAjout; }
    public JTextField getTfNomAction() { return tfNomAction; }
    public JComboBox<String> getCbTypeAction() { return cbTypeAction; }
    public void updateUI() { tableModel.fireTableDataChanged(); }
    public void setStatus(String m) { statusBar.setText(m); }
    public void log(String m) { logResult(m); }
}
