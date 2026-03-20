package com.videojuegos.model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModeloTablaVideojuego extends AbstractTableModel {

    private final String[] columnas = {"ID", "Nombre", "Plataforma", "Genero", "Lanzamiento"};
    private List<Videojuego> lista = new ArrayList<>();

    public void setLista(List<Videojuego> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public Videojuego getVideojuego(int fila) {
        return lista.get(fila);
    }

    @Override public int getRowCount()    { return lista.size(); }
    @Override public int getColumnCount() { return columnas.length; }
    @Override public String getColumnName(int col) { return columnas[col]; }

    @Override
    public Object getValueAt(int fila, int columna) {
        Videojuego v = lista.get(fila);
        switch (columna) {
            case 0: return v.getId();
            case 1: return v.getNombre();
            case 2: return v.getPlataforma();
            case 3: return v.getGenero();
            case 4: return v.getLanzamiento();
        }
        return null;
    }
}
