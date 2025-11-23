package minithesis;

import javax.swing.*;

public class SuppliersPanel extends JPanel {

    public SuppliersPanel() {
        setLayout(null);

        JLabel title = new JLabel("Suppliers List");
        title.setBounds(20, 20, 200, 25);
        add(title);

        String[] columns = {"Supplier Name", "Product", "Price"};
        Object[][] data = {
            {"TechSupplier Inc.", "Mouse", "₱200"},
            {"KeyMaster Corp.", "Keyboard", "₱350"}
        };

        JTable table = new JTable(data, columns);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 60, 640, 300);
        add(scroll);

        JButton addBtn = new JButton("Add Supplier");
        addBtn.setBounds(20, 380, 150, 30);
        add(addBtn);
    }
}
