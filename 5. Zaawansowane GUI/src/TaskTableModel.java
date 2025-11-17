import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TaskTableModel extends AbstractTableModel {

    private List<Task> tasks;
    private String[] kolumny = {"Nazwa", "Status", "Priorytet"};

    public TaskTableModel(List<Task> tasks) {
        this.tasks = tasks;
    }

    @Override
    public int getRowCount() { return tasks.size(); }

    @Override
    public int getColumnCount() { return kolumny.length; }

    @Override
    public String getColumnName(int column) { return kolumny[column]; }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == 1) return Boolean.class; // status → checkbox
        return String.class;
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return column == 1; // edytowalny tylko status (checkbox)
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Task t = tasks.get(rowIndex);
        switch (columnIndex) {
            case 0: return t.getNazwa();
            case 1: return t.isUkonczone();
            case 2: return t.getPriorytet();
        }
        return null;
    }

    @Override
    public void setValueAt(Object aValue, int row, int col) {
        Task t = tasks.get(row);
        if (col == 1) {
            t.setUkonczone((boolean) aValue);
        }
        fireTableRowsUpdated(row, row);
    }

    public void addTask(Task t) {
        tasks.add(t);
        fireTableRowsInserted(tasks.size() - 1, tasks.size() - 1);
    }

    public void removeTask(int index) {
        tasks.remove(index);
        fireTableRowsDeleted(index, index);
    }
}
