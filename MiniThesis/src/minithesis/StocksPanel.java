package minithesis;

import javax.swing.*;
import java.util.*;

public class StocksPanel extends JPanel {

    JTable table;

    public StocksPanel() {
        setLayout(null);

        JLabel title = new JLabel("Stocks");
        title.setBounds(20, 10, 200, 20);
        add(title);

        loadTable();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 40, 470, 350);
        add(scroll);

        JButton addBtn = new JButton("Update Stock");
        addBtn.setBounds(20, 400, 150, 30);
        add(addBtn);

        addBtn.addActionListener(e -> addStock());
    }

    private void loadTable() {
        List<String> list = InventoryFile.readSection("STOCKS");

        String[] columns = {"ID", "Name", "Quantity"};
        Object[][] data = new Object[list.size()][3];

        for (int i = 0; i < list.size(); i++) {
            String[] split = list.get(i).split(",");
            data[i][0] = split[0];
            data[i][1] = split[1];
            data[i][2] = split[2];
        }

        table = new JTable(data, columns);
    }

    private void addStock() {
        String id = JOptionPane.showInputDialog("Product ID:");
        String name = JOptionPane.showInputDialog("Name:");
        String qty = JOptionPane.showInputDialog("Quantity:");

        if (id == null || name == null || qty == null) return;

        InventoryFile.addToSection("STOCKS", id + "," + name + "," + qty);

        removeAll();
        new StocksPanel().copyTo(this);
    }

    private void copyTo(StocksPanel panel) {
        panel.setLayout(null);
        for (java.awt.Component c : this.getComponents()) panel.add(c);
        panel.revalidate();
        panel.repaint();
    }
}
