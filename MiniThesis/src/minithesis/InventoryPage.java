package minithesis;

import javax.swing.*;

public class InventoryPage {

    JFrame invFrame = new JFrame("Inventory Manager");
    JTabbedPane tabs = new JTabbedPane();

    public InventoryPage() {

        invFrame.setSize(520, 520);
        invFrame.setLayout(null);
        invFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        invFrame.setLocationRelativeTo(null);

        tabs.setBounds(0, 0, 520, 520);

        tabs.addTab("Products", new ProductsPanel());
        tabs.addTab("Stocks", new StocksPanel());
        tabs.addTab("Suppliers", new SuppliersPanel());
        tabs.addTab("Sales", new SalesPanel());

        invFrame.add(tabs);
        invFrame.setVisible(true);
    }
}
