package minithesis;

import javax.swing.*;
import java.util.*;

public class ProductsPanel extends JPanel {

    JTable table;
    Object[][] data;

    public ProductsPanel() {
        setLayout(null);

        JLabel title = new JLabel("Products");
        title.setBounds(20, 10, 200, 20);
        add(title);

        loadTable();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 40, 470, 350);
        add(scroll);

        JButton addBtn = new JButton("Add Product");
        addBtn.setBounds(20, 400, 150, 30);
        add(addBtn);

        addBtn.addActionListener(e -> addProduct());
    }

    private void loadTable() {
        List<String> list = InventoryFile.readSection("PRODUCTS");

        String[] columns = {"ID", "Name", "Category"};
        data = new Object[list.size()][3];

        for (int i = 0; i < list.size(); i++) {
            String[] split = list.get(i).split(",");
            data[i][0] = split[0];
            data[i][1] = split[1];
            data[i][2] = split[2];
        }

        table = new JTable(data, columns);
    }

    private void addProduct() {
        String id = JOptionPane.showInputDialog("Product ID:");
        String name = JOptionPane.showInputDialog("Product Name:");
        String cat = JOptionPane.showInputDialog("Category:");

        if (id == null || name == null || cat == null) return;

        InventoryFile.addToSection("PRODUCTS", id + "," + name + "," + cat);

        removeAll();
        new ProductsPanel().copyTo(this);
    }

    private void copyTo(ProductsPanel panel) {
        panel.setLayout(null);
        for (java.awt.Component c : this.getComponents()) panel.add(c);
        panel.revalidate();
        panel.repaint();
    }
}
