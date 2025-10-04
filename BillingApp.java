//import javax.swing.*;
//import java.awt.*;
//import java.sql.*;
//import java.util.ArrayList;
//
//public class BillingApp extends JFrame {
//
//    JTextArea billArea;
//    JLabel totalLabel;
//    double totalAmount = 0;
//
//    public BillingApp() {
//        setTitle("Super Market Billing System");
//        setSize(800, 500);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        setLayout(new BorderLayout());
//
//        // Title
//        JLabel title = new JLabel("Super Market Billing", JLabel.CENTER);
//        title.setFont(new Font("Arial", Font.BOLD, 24));
//        add(title, BorderLayout.NORTH);
//
//        // Center - Product Panel
//        JPanel productPanel = new JPanel(new GridLayout(0, 2, 10, 10));
//        ArrayList<Product> products = fetchProducts();
//
//        for (Product product : products) {
//            JButton btn = new JButton("Add " + product.name + " (₹" + product.price + ")");
//            btn.addActionListener(e -> addToBill(product));
//            productPanel.add(btn);
//        }
//
//        add(productPanel, BorderLayout.CENTER);
//
//        // Right - Bill Area + Buttons
//        JPanel rightPanel = new JPanel(new BorderLayout());
//
//        billArea = new JTextArea();
//        billArea.setEditable(false);
//        JScrollPane scrollPane = new JScrollPane(billArea);
//        rightPanel.add(scrollPane, BorderLayout.CENTER);
//
//        // Bottom of right panel - total + buttons
//        JPanel bottomPanel = new JPanel(new GridLayout(1, 3));
//
//        totalLabel = new JLabel("Total: ₹0.0", JLabel.CENTER);
//        bottomPanel.add(totalLabel);
//
//        JButton clearBtn = new JButton("Clear");
//        clearBtn.addActionListener(e -> clearBill());
//        bottomPanel.add(clearBtn);
//
//        JButton genBtn = new JButton("Generate Bill");
//        genBtn.addActionListener(e -> generateBill());
//        bottomPanel.add(genBtn);
//
//        rightPanel.add(bottomPanel, BorderLayout.SOUTH);
//
//        add(rightPanel, BorderLayout.EAST);
//
//        setVisible(true);
//    }
//
//    private void addToBill(Product product) {
//        billArea.append(product.name + " - ₹" + product.price + "\n");
//        totalAmount += product.price;
//        totalLabel.setText("Total: ₹" + totalAmount);
//    }
//
//    private void clearBill() {
//        billArea.setText("");
//        totalAmount = 0;
//        totalLabel.setText("Total: ₹0.0");
//    }
//
//    private void generateBill() {
//        billArea.append("\n--- BILL GENERATED ---\nTotal: ₹" + totalAmount + "\nThank you!");
//    }
//
//    private ArrayList<Product> fetchProducts() {
//        ArrayList<Product> products = new ArrayList<>();
//        try (Connection con = DBConnection.getConnection();
//             Statement stmt = con.createStatement();
//             ResultSet rs = stmt.executeQuery("SELECT * FROM products")) {
//
//            while (rs.next()) {
//                products.add(new Product(
//                        rs.getInt("id"),
//                        rs.getString("name"),
//                        rs.getDouble("price")));
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return products;
//    }
//
//    public static void main(String[] args) {
//        new BillingApp();
//    }
//}


//attempt2

//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//import javax.swing.table.TableCellRenderer;
//import java.awt.*;
//import java.awt.event.*;
//import java.sql.*;
//import java.util.ArrayList;
//
//public class BillingApp extends JFrame {
//    private JTable productTable, cartTable;
//    private JTextArea billArea;
//    private JLabel totalLabel;
//    private double total = 0;
//    private int serial = 1;
//    private DefaultTableModel cartModel;
//
//    private static class Product {
//        String name;
//        double price;
//
//        Product(String name, double price) {
//            this.name = name;
//            this.price = price;
//        }
//    }
//
//    private static class CartItem {
//        String name;
//        int qty;
//        double price;
//
//        CartItem(String name, int qty, double price) {
//            this.name = name;
//            this.qty = qty;
//            this.price = price;
//        }
//    }
//
//    private final ArrayList<CartItem> cart = new ArrayList<>();
//
//    public BillingApp() {
//        setTitle("Super Market Billing System");
//        setSize(1100, 650);
//        setLayout(new BorderLayout());
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//
//        JLabel titleLabel = new JLabel("Super Market Billing", SwingConstants.CENTER);
//        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
//        add(titleLabel, BorderLayout.NORTH);
//
//        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
//        splitPane.setResizeWeight(0.5);
//        add(splitPane, BorderLayout.CENTER);
//
//        // Left: Product + Cart
//        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
//
//        // Product list with Qty and Add to Cart buttons
//        JPanel productPanel = new JPanel(new BorderLayout(5, 5));
//        productPanel.setBorder(BorderFactory.createTitledBorder("Product List"));
//
//        DefaultTableModel productModel = new DefaultTableModel(new Object[]{"Product", "Price", "Qty", "Action"}, 0) {
//            @Override
//            public boolean isCellEditable(int row, int column) {
//                return column == 2 || column == 3;
//            }
//        };
//        productTable = new JTable(productModel);
//
//        productTable.getColumn("Qty").setCellEditor(new DefaultCellEditor(new JSpinner(new SpinnerNumberModel(1, 1, 100, 1))));
//        productTable.getColumn("Action").setCellRenderer(new ButtonRenderer());
//        productTable.getColumn("Action").setCellEditor(new ButtonEditor(new JCheckBox()));
//
//        JScrollPane productScroll = new JScrollPane(productTable);
//        productPanel.add(productScroll, BorderLayout.CENTER);
//
//        // Cart list
//        JPanel cartPanel = new JPanel(new BorderLayout(5, 5));
//        cartPanel.setBorder(BorderFactory.createTitledBorder("Cart"));
//        cartModel = new DefaultTableModel(new Object[]{"S.No", "Product", "Qty", "Price", "Total"}, 0);
//        cartTable = new JTable(cartModel);
//        JScrollPane cartScroll = new JScrollPane(cartTable);
//        cartPanel.add(cartScroll, BorderLayout.CENTER);
//
//        leftPanel.add(productPanel, BorderLayout.NORTH);
//        leftPanel.add(cartPanel, BorderLayout.CENTER);
//        splitPane.setLeftComponent(leftPanel);
//
//        // Right: Bill Panel
//        JPanel billPanel = new JPanel(new BorderLayout(10, 10));
//        billPanel.setBorder(BorderFactory.createTitledBorder("Bill"));
//
//        billArea = new JTextArea();
//        billArea.setEditable(false);
//        JScrollPane billScroll = new JScrollPane(billArea);
//        billPanel.add(billScroll, BorderLayout.CENTER);
//
//        JPanel billBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
//        totalLabel = new JLabel("Total: ₹0.0");
//        JButton clearBtn = new JButton("Clear");
//        JButton generateBtn = new JButton("Generate Bill");
//
//        billBottom.add(totalLabel);
//        billBottom.add(clearBtn);
//        billBottom.add(generateBtn);
//        billPanel.add(billBottom, BorderLayout.SOUTH);
//
//        splitPane.setRightComponent(billPanel);
//
//        generateBtn.addActionListener(e -> generateBill());
//        clearBtn.addActionListener(e -> clearBill());
//
//        fetchAndDisplayProducts();
//
//        setVisible(true);
//    }
//
//    private void fetchAndDisplayProducts() {
//        DefaultTableModel model = (DefaultTableModel) productTable.getModel();
//        try (Connection con = DBConnection.getConnection();
//             Statement stmt = con.createStatement();
//             ResultSet rs = stmt.executeQuery("SELECT * FROM products")) {
//
//            while (rs.next()) {
//                String name = rs.getString("name");
//                double price = rs.getDouble("price");
//                model.addRow(new Object[]{name, price, 1, "Add to Cart"});
//            }
//
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "Failed to fetch products.", "Error", JOptionPane.ERROR_MESSAGE);
//            e.printStackTrace();
//        }
//    }
//
//    private void addToCart(String name, double price, int qty) {
//        double itemTotal = qty * price;
//        cart.add(new CartItem(name, qty, price));
//        cartModel.addRow(new Object[]{serial++, name, qty, price, itemTotal});
//
//        total += itemTotal;
//        totalLabel.setText("Total: ₹" + total);
//    }
//
//    private void generateBill() {
//        billArea.setText("S.No\tProduct\tQty\tPrice\tTotal\n---------------------------------------\n");
//        int sNo = 1;
//        for (CartItem item : cart) {
//            double lineTotal = item.qty * item.price;
//            billArea.append(sNo++ + "\t" + item.name + "\t" + item.qty + "\t" + item.price + "\t" + lineTotal + "\n");
//        }
//        billArea.append("\nTotal Amount: ₹" + total + "\nThank you!");
//    }
//
//    private void clearBill() {
//        cart.clear();
//        cartModel.setRowCount(0);
//        total = 0;
//        serial = 1;
//        totalLabel.setText("Total: ₹0.0");
//        billArea.setText("");
//    }
//
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(BillingApp::new);
//    }
//
//    class ButtonRenderer extends JButton implements TableCellRenderer {
//        public ButtonRenderer() {
//            setOpaque(true);
//        }
//
//        public Component getTableCellRendererComponent(JTable table, Object value,
//                                                       boolean isSelected, boolean hasFocus, int row, int column) {
//            setText((value == null) ? "" : value.toString());
//            return this;
//        }
//    }
//
//    class ButtonEditor extends DefaultCellEditor {
//        private JButton button;
//        private String label;
//        private boolean isPushed;
//        private int row;
//
//        public ButtonEditor(JCheckBox checkBox) {
//            super(checkBox);
//            button = new JButton();
//            button.setOpaque(true);
//            button.addActionListener(e -> fireEditingStopped());
//        }
//
//        public Component getTableCellEditorComponent(JTable table, Object value,
//                                                     boolean isSelected, int row, int column) {
//            this.label = (value == null) ? "" : value.toString();
//            button.setText(label);
//            this.row = row;
//            isPushed = true;
//            return button;
//        }
//
//        public Object getCellEditorValue() {
//            if (isPushed) {
//                String name = productTable.getValueAt(row, 0).toString();
//                double price = Double.parseDouble(productTable.getValueAt(row, 1).toString());
//                int qty = Integer.parseInt(productTable.getValueAt(row, 2).toString());
//                addToCart(name, price, qty);
//            }
//            isPushed = false;
//            return label;
//        }
//
//        public boolean stopCellEditing() {
//            isPushed = false;
//            return super.stopCellEditing();
//        }
//
//        protected void fireEditingStopped() {
//            super.fireEditingStopped();
//        }
//    }
//}



//attempt3


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

import java.sql.*;
import java.util.ArrayList;

public class BillingApp extends JFrame {
    private JTable productTable, cartTable;
    private JTextArea billArea;
    private JLabel totalLabel;
    private double total = 0;
    private int serial = 1;
    private DefaultTableModel cartModel;

    private static class Product {
        String name;
        double price;

        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    private static class CartItem {
        String name;
        int qty;
        double price;

        CartItem(String name, int qty, double price) {
            this.name = name;
            this.qty = qty;
            this.price = price;
        }
    }

    private final ArrayList<CartItem> cart = new ArrayList<>();

    public BillingApp() {
        setTitle("Super Market Billing System");
        setSize(1100, 650);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel titleLabel = new JLabel("Super Market Billing", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setResizeWeight(0.5);
        add(splitPane, BorderLayout.CENTER);

        // Left: Product + Cart
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));

        // Product list with Qty and Add to Cart buttons
        JPanel productPanel = new JPanel(new BorderLayout(5, 5));
        productPanel.setBorder(BorderFactory.createTitledBorder("Product List"));

        DefaultTableModel productModel = new DefaultTableModel(new Object[]{"Product", "Price", "Qty", "Action"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2 || column == 3;
            }
        };
        productTable = new JTable(productModel);
        productTable.getColumn("Qty").setCellEditor((TableCellEditor) new SpinnerEditor());
        productTable.getColumn("Action").setCellRenderer(new ButtonRenderer());
        productTable.getColumn("Action").setCellEditor(new ButtonEditor(new JCheckBox()));

        JScrollPane productScroll = new JScrollPane(productTable);
        productPanel.add(productScroll, BorderLayout.CENTER);

        // Cart list
        JPanel cartPanel = new JPanel(new BorderLayout(5, 5));
        cartPanel.setBorder(BorderFactory.createTitledBorder("Cart"));
        cartModel = new DefaultTableModel(new Object[]{"S.No", "Product", "Qty", "Price", "Total"}, 0);
        cartTable = new JTable(cartModel);
        JScrollPane cartScroll = new JScrollPane(cartTable);
        cartPanel.add(cartScroll, BorderLayout.CENTER);

        leftPanel.add(productPanel, BorderLayout.NORTH);
        leftPanel.add(cartPanel, BorderLayout.CENTER);
        splitPane.setLeftComponent(leftPanel);

        // Right: Bill Panel
        JPanel billPanel = new JPanel(new BorderLayout(10, 10));
        billPanel.setBorder(BorderFactory.createTitledBorder("Bill"));

        billArea = new JTextArea();
        billArea.setEditable(false);
        JScrollPane billScroll = new JScrollPane(billArea);
        billPanel.add(billScroll, BorderLayout.CENTER);

        JPanel billBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalLabel = new JLabel("Total: ₹0.0");
        JButton clearBtn = new JButton("Clear");
        JButton generateBtn = new JButton("Generate Bill");

        billBottom.add(totalLabel);
        billBottom.add(clearBtn);
        billBottom.add(generateBtn);
        billPanel.add(billBottom, BorderLayout.SOUTH);

        splitPane.setRightComponent(billPanel);

        generateBtn.addActionListener(e -> generateBill());
        clearBtn.addActionListener(e -> clearBill());

        fetchAndDisplayProducts();

        setVisible(true);
    }

    private void fetchAndDisplayProducts() {
        DefaultTableModel model = (DefaultTableModel) productTable.getModel();
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM products")) {

            while (rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                model.addRow(new Object[]{name, price, 1, "Add to Cart"});
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to fetch products.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void addToCart(String name, double price, int qty) {
        double itemTotal = qty * price;
        cart.add(new CartItem(name, qty, price));
        cartModel.addRow(new Object[]{serial++, name, qty, price, itemTotal});

        total += itemTotal;
        totalLabel.setText("Total: ₹" + total);
    }

    private void generateBill() {
        billArea.setText("S.No\tProduct\tQty\tPrice\tTotal\n----------------------------------------------------------------------------------\n");
        int sNo = 1;
        for (CartItem item : cart) {
            double lineTotal = item.qty * item.price;
            billArea.append(sNo++ + "\t" + item.name + "\t" + item.qty + "\t" + item.price + "\t" + lineTotal + "\n");
        }
        billArea.append("\nTotal Amount: ₹" + total + "\nThank you!");
    }

    private void clearBill() {
        cart.clear();
        cartModel.setRowCount(0);
        total = 0;
        serial = 1;
        totalLabel.setText("Total: ₹0.0");
        billArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BillingApp::new);
    }

    // Spinner for Qty
    class SpinnerEditor extends AbstractCellEditor implements TableCellEditor {
        private final JSpinner spinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));

        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            spinner.setValue(value != null ? value : 1);
            return spinner;
        }

        public Object getCellEditorValue() {
            return spinner.getValue();
        }
    }

    // Button Renderer
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }

        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            setText((value == null) ? "" : value.toString());
            return this;
        }
    }

    // Button Editor (for Add to Cart)
    class ButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private String label;
        private boolean isPushed;
        private int row;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            this.label = (value == null) ? "" : value.toString();
            button.setText(label);
            this.row = row;
            isPushed = true;
            return button;
        }

        public Object getCellEditorValue() {
            if (isPushed) {
                String name = productTable.getValueAt(row, 0).toString();
                double price = Double.parseDouble(productTable.getValueAt(row, 1).toString());
                int qty = Integer.parseInt(productTable.getValueAt(row, 2).toString());
                addToCart(name, price, qty);
            }
            isPushed = false;
            return label;
        }

        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }

        protected void fireEditingStopped() {
            super.fireEditingStopped();
        }
    }
}
