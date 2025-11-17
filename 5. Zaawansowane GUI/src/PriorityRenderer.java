import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class PriorityRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        Component c = super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);

        String priorytet = (String) value;

        if ("Wysoki".equals(priorytet)) {
            c.setBackground(Color.PINK);
        } else {
            c.setBackground(isSelected ? table.getSelectionBackground() : Color.WHITE);
        }

        return c;
    }
}
