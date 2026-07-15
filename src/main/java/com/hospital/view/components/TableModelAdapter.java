package com.hospital.view.components;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class TableModelAdapter<T> extends AbstractTableModel {

    private final List<ColumnConfig<T>> columns;
    private List<T> data = new ArrayList<>();

    public TableModelAdapter(List<ColumnConfig<T>> columns) {
        this.columns = columns;
    }

    public void setData(List<T> data) {
        this.data = new ArrayList<>(data);
        fireTableDataChanged();
    }

    public T getRow(int rowIndex) {
        return data.get(rowIndex);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return columns.size();
    }

    @Override
    public String getColumnName(int column) {
        return columns.get(column).header();
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        T entidad = data.get(rowIndex);
        Object valor = columns.get(columnIndex).valueExtractor().apply(entidad);
        return valor == null ? "" : valor;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }
}
