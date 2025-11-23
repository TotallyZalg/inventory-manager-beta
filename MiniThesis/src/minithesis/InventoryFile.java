package minithesis;

import java.io.*;
import java.util.*;

public class InventoryFile {

    private static final String FILE_PATH = "inventory.txt";

    // ---------------------------------------------------------
    // Ensure the inventory file exists
    // ---------------------------------------------------------
    public static void initializeFile() {
        File f = new File(FILE_PATH);
        try {
            if (!f.exists()) {
                f.createNewFile();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------------------------------------------------
    // READ A SECTION (OLD SYSTEM)
    // Format expected:
    // PRODUCTS:id,name,cat
    // STOCKS:id,name,qty
    // SALES:name,qty,total
    // ---------------------------------------------------------
    public static List<String> readSection(String sectionName) {
        initializeFile();
        List<String> out = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;

            while ((line = br.readLine()) != null) {

                if (line.startsWith(sectionName + ":")) {
                    String data = line.substring((sectionName + ":").length());
                    out.add(data);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return out;
    }

    // ---------------------------------------------------------
    // APPEND TO A SECTION (OLD SYSTEM)
    // ---------------------------------------------------------
    public static void addToSection(String sectionName, String text) {
        initializeFile();

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH, true))) {
            pw.println(sectionName + ":" + text);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------------------------------------------------
    // NEW SYSTEM: loadProducts() (name;price;qty;supplier)
    // ---------------------------------------------------------
    public static List<String[]> loadProducts() {
        initializeFile();

        List<String[]> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;

            while ((line = br.readLine()) != null) {

                // OLD-LINE? Skip because it uses ":"
                if (line.contains(":")) continue;

                String[] d = line.split(";");

                if (d.length < 4) {
                    d = fixCorruptedLine(d);
                }

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Always return 4 fields
    private static String[] fixCorruptedLine(String[] d) {
        String name = d.length > 0 ? d[0] : "Unknown";
        String price = d.length > 1 ? d[1] : "0";
        String qty = d.length > 2 ? d[2] : "0";
        String supplier = d.length > 3 ? d[3] : "Unknown";

        return new String[]{name, price, qty, supplier};
    }

    // ---------------------------------------------------------
    // Save new/updated product
    // ---------------------------------------------------------
    public static void saveProduct(String name, String price, String qty, String supplier) {

        initializeFile();

        List<String[]> products = loadProducts();
        List<String> output = new ArrayList<>();

        // Keep old ":SECTION" lines untouched
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;

            while ((line = br.readLine()) != null) {

                if (line.contains(":")) {
                    output.add(line);
                    continue;
                }

                String[] p = line.split(";");

                if (p.length >= 1 && p[0].equalsIgnoreCase(name)) {
                    continue; // replace it later
                }

                output.add(line);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // ADD updated/new product
        output.add(name + ";" + price + ";" + qty + ";" + supplier);

        writeLines(output);
    }

    // ---------------------------------------------------------
    // Delete a product (new system)
    // ---------------------------------------------------------
    public static void deleteProduct(String name) {

        initializeFile();

        List<String> output = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;

            while ((line = br.readLine()) != null) {

                if (line.contains(":")) {
                    output.add(line);
                    continue;
                }

                String[] p = line.split(";");

                if (p.length >= 1 && p[0].equalsIgnoreCase(name)) {
                    continue; // skip delete
                }

                output.add(line);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        writeLines(output);
    }

    // ---------------------------------------------------------
    // Write entire file
    // ---------------------------------------------------------
    private static void writeLines(List<String> lines) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (String s : lines) {
                pw.println(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
