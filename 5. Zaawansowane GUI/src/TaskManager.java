import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManager extends JFrame {

    private TaskTableModel model;
    private JTable tabela;

    public TaskManager() {

        setTitle("Menedżer Zadań");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // --- MODEL I TABELA ---
        List<Task> listaZadan = new ArrayList<>();
        model = new TaskTableModel(listaZadan);
        tabela = new JTable(model);

        // Renderer priorytetu
        tabela.getColumnModel().getColumn(2).setCellRenderer(new PriorityRenderer());

        // --- LEWY PANEL KONTROLNY ---
        JPanel panelLewy = new JPanel();
        panelLewy.setLayout(new GridLayout(2, 1, 10, 10));

        JButton btnDodaj = new JButton("Dodaj Zadanie");
        JButton btnUsun = new JButton("Usuń Wybrane");

        panelLewy.add(btnDodaj);
        panelLewy.add(btnUsun);

        // --- ZDARZENIA ---
        btnDodaj.addActionListener(e -> dodajZadanie());
        btnUsun.addActionListener(e -> usunZaznaczone());

        // --- PRAWY PANEL (tabela) ---
        JScrollPane scroll = new JScrollPane(tabela);

        // --- GŁÓWNY PODZIAŁ OKNA ---
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelLewy, scroll);
        split.setDividerLocation(150);

        add(split);
    }

    private void dodajZadanie() {
        String nazwa = JOptionPane.showInputDialog(this, "Wpisz nazwę zadania:");
        if (nazwa == null || nazwa.isBlank()) return;

        String[] poziomy = {"Niski", "Normalny", "Wysoki"};
        String priorytet = (String) JOptionPane.showInputDialog(
                this,
                "Wybierz priorytet:",
                "Priorytet",
                JOptionPane.QUESTION_MESSAGE,
                null,
                poziomy,
                "Normalny"
        );

        model.addTask(new Task(nazwa, false, priorytet));
    }

    private void usunZaznaczone() {
        int row = tabela.getSelectedRow();
        if (row >= 0) {
            model.removeTask(row);
        } else {
            JOptionPane.showMessageDialog(this, "Nie wybrano zadania!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskManager().setVisible(true));
    }
}
