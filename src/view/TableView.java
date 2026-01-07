package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class TableView extends JFrame {

    public TableView(String title, String[] columns, List<String[]> data) {

        setTitle(title);
        setSize(600, 400);
        setLocationRelativeTo(null);

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (String[] row : data) {
            model.addRow(row);
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane);
    }
}

