package iot.model;
import iot.model.*;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class AppareilTableModel extends AbstractTableModel {
    private final GestionIoT gestion;
    private final String[] cols = {"ID", "Type", "Nom", "Connecté"};

    public AppareilTableModel(GestionIoT g) { this.gestion = g; }

    @Override public int getRowCount() { return gestion.getAppareils().size(); }
    @Override public int getColumnCount() { return cols.length; }
    @Override public String getColumnName(int c) { return cols[c]; }

    @Override
    public Object getValueAt(int row, int col) {
        AppareilConnecte a = gestion.getAppareils().get(row);
        switch (col) {
            case 0: return a.getId();
            case 1: return a.getType();
            case 2: return a.getNom();
            case 3: return a.isConnecte() ? "Oui" : "Non";
            default: return "";
        }
    }
}