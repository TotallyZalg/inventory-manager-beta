package minithesis;

import javax.swing.*;

public class SalesPanel extends JPanel {

    public SalesPanel() {
        setLayout(null);

        JLabel title = new JLabel("Sales Records");
        title.setBounds(20, 20, 200, 25);
        add(title);

        String[] columns = {"Product", "Quantity Sold", "Total Sales"};
        Object[][] data = {
            {"Mouse", 10, "₱2000"},
            {"Keyboard", 5, "₱1750"}
        };

        JTable table = new JTable(data, columns);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 60, 640, 300);
        add(scroll);

        JButton addBtn = new JButton("Add Sale Record");
        addBtn.setBounds(20, 380, 150, 30);
        add(addBtn);
    }
}
