/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package campusfoodordering;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

public class OrderingGUI extends JFrame {

    // ===== COLOURS =====
    private final Color NAVY = new Color(25, 43, 65);
    private final Color CREAM = new Color(248, 247, 243);
    private final Color WHITE = Color.WHITE;
    private final Color ORANGE = new Color(218, 139, 65);
    private final Color GREEN = new Color(39, 145, 105);
    private final Color RED = new Color(195, 75, 75);
    private final Color TEXT = new Color(48, 55, 63);
    private final Color GREY = new Color(120, 125, 130);

    // ===== MENU AND ORDER =====
    private final List<MenuItem> menu = new ArrayList<>();
    private final LinkedHashMap<String, CartItem> cart =
            new LinkedHashMap<>();

    private JPanel menuPanel;
    private JPanel menuCardsPanel;

    private JTextField searchField;
    private JComboBox<String> categoryBox;

    private JTable cartTable;
    private DefaultTableModel cartModel;

    private JLabel subtotalLabel;
    private JLabel totalLabel;
    private JLabel itemCountLabel;

    // ===== MENU ITEM CLASS =====
    static class MenuItem {
        String id;
        String name;
        String description;
        String category;
        double price;

        MenuItem(String id, String name, String description,
                 String category, double price) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.category = category;
            this.price = price;
        }
    }

    // ===== CART ITEM CLASS =====
    static class CartItem {
        MenuItem item;
        int quantity;

        CartItem(MenuItem item, int quantity) {
            this.item = item;
            this.quantity = quantity;
        }

        double getSubtotal() {
            return item.price * quantity;
        }
    }

    // ===== CONSTRUCTOR =====
    public OrderingGUI() {

        setTitle("Campus Café | Food Ordering System");
        setSize(1250, 800);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(CREAM);

        loadMenuItems();

        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(CREAM);

        mainPanel.add(createHeader(), BorderLayout.NORTH);
        mainPanel.add(createMainContent(), BorderLayout.CENTER);
        mainPanel.add(createFooter(), BorderLayout.SOUTH);

        add(mainPanel);

        refreshMenu();
        refreshCart();
    }

    // ===== LOAD 20 MENU ITEMS =====
    private void loadMenuItems() {

        // FOOD
        menu.add(new MenuItem("F001", "Nasi Lemak",
                "Traditional coconut rice with sambal",
                "Food", 6.00));

        menu.add(new MenuItem("F002", "Fried Rice",
                "Fragrant fried rice with vegetables",
                "Food", 8.00));

        menu.add(new MenuItem("F003", "Chicken Rice",
                "Steamed rice served with chicken",
                "Food", 7.00));

        menu.add(new MenuItem("F004", "Mee Goreng",
                "Malaysian-style fried noodles",
                "Food", 6.50));

        menu.add(new MenuItem("F005", "Chicken Burger",
                "Crispy chicken burger with fresh lettuce",
                "Food", 9.00));

        menu.add(new MenuItem("F006", "Spaghetti",
                "Pasta with rich tomato sauce",
                "Food", 10.00));

        menu.add(new MenuItem("F007", "Chicken Chop",
                "Grilled chicken with black pepper sauce",
                "Food", 13.00));

        menu.add(new MenuItem("F008", "Fish and Chips",
                "Crispy fish served with fries",
                "Food", 12.00));

        menu.add(new MenuItem("F009", "French Fries",
                "Golden crispy potato fries",
                "Food", 5.00));

        menu.add(new MenuItem("F010", "Sandwich",
                "Fresh sandwich with egg and vegetables",
                "Food", 6.00));

        // DRINKS
        menu.add(new MenuItem("D001", "Iced Milo",
                "Chocolate malt drink served cold",
                "Drinks", 3.50));

        menu.add(new MenuItem("D002", "Iced Lemon Tea",
                "Refreshing lemon tea",
                "Drinks", 3.00));

        menu.add(new MenuItem("D003", "Orange Juice",
                "Fresh orange-flavoured juice",
                "Drinks", 4.00));

        menu.add(new MenuItem("D004", "Mineral Water",
                "Bottled drinking water",
                "Drinks", 1.50));

        menu.add(new MenuItem("D005", "Iced Coffee",
                "Chilled coffee with milk",
                "Drinks", 4.50));

        menu.add(new MenuItem("D006", "Hot Chocolate",
                "Warm chocolate drink",
                "Drinks", 4.00));

        menu.add(new MenuItem("D007", "Strawberry Milk",
                "Sweet strawberry milk",
                "Drinks", 4.00));

        menu.add(new MenuItem("D008", "Green Tea",
                "Refreshing green tea",
                "Drinks", 3.00));

        menu.add(new MenuItem("D009", "Watermelon Juice",
                "Refreshing watermelon drink",
                "Drinks", 4.50));

        menu.add(new MenuItem("D010", "Vanilla Milkshake",
                "Creamy vanilla milkshake",
                "Drinks", 6.00));
    }

    // ===== HEADER =====
    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(25, 35, 25, 35));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel title = new JLabel("CAMPUS CAFÉ");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "Fresh food. Great taste. Easy ordering.");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(215, 220, 230));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(7));
        titlePanel.add(subtitle);

        JLabel badge = new JLabel(" FOOD & DRINKS ");
        badge.setOpaque(true);
        badge.setBackground(ORANGE);
        badge.setForeground(WHITE);
        badge.setFont(new Font("Arial", Font.BOLD, 13));
        badge.setBorder(new EmptyBorder(10, 15, 10, 15));

        header.add(titlePanel, BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);

        return header;
    }

    // ===== MAIN CONTENT =====
    private JPanel createMainContent() {

        JPanel content = new JPanel(new BorderLayout(18, 0));
        content.setBackground(CREAM);
        content.setBorder(new EmptyBorder(20, 20, 15, 20));

        content.add(createMenuSection(), BorderLayout.CENTER);
        content.add(createCartSection(), BorderLayout.EAST);

        return content;
    }

    // ===== MENU SECTION =====
    private JPanel createMenuSection() {

        menuPanel = new JPanel(new BorderLayout(0, 15));
        menuPanel.setBackground(CREAM);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(CREAM);

        JLabel heading = new JLabel("OUR MENU");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(NAVY);

        JPanel filterPanel = new JPanel(new BorderLayout(10, 0));
        filterPanel.setBackground(CREAM);

        searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(180, 38));
        searchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 220, 220)),
                        new EmptyBorder(5, 10, 5, 10)));

        searchField.setToolTipText("Search food or drinks");

        categoryBox = new JComboBox<>(
                new String[]{"All", "Food", "Drinks"});

        categoryBox.setFont(new Font("Arial", Font.PLAIN, 14));
        categoryBox.setPreferredSize(new Dimension(110, 38));

        filterPanel.add(searchField, BorderLayout.CENTER);
        filterPanel.add(categoryBox, BorderLayout.EAST);

        JPanel headingPanel = new JPanel(new BorderLayout());
        headingPanel.setBackground(CREAM);
        headingPanel.add(heading, BorderLayout.NORTH);

        topPanel.add(headingPanel, BorderLayout.NORTH);
        topPanel.add(filterPanel, BorderLayout.CENTER);

        menuCardsPanel = new JPanel(new GridLayout(0, 2, 12, 12));
        menuCardsPanel.setBackground(CREAM);
        menuCardsPanel.setBorder(new EmptyBorder(5, 2, 5, 5));

        JScrollPane scrollPane = new JScrollPane(menuCardsPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);
        scrollPane.getViewport().setBackground(CREAM);

        menuPanel.add(topPanel, BorderLayout.NORTH);
        menuPanel.add(scrollPane, BorderLayout.CENTER);

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {
            public void insertUpdate(
                    javax.swing.event.DocumentEvent e) {
                refreshMenu();
            }

            public void removeUpdate(
                    javax.swing.event.DocumentEvent e) {
                refreshMenu();
            }

            public void changedUpdate(
                    javax.swing.event.DocumentEvent e) {
                refreshMenu();
            }
        });

        categoryBox.addActionListener(e -> refreshMenu());

        return menuPanel;
    }

    // ===== CREATE MENU CARDS =====
    private void refreshMenu() {

        if (menuCardsPanel == null) return;

        menuCardsPanel.removeAll();

        String search = searchField.getText()
                .trim().toLowerCase();

        String category = (String) categoryBox.getSelectedItem();

        int count = 0;

        for (MenuItem item : menu) {

            boolean matchesSearch =
                    item.name.toLowerCase().contains(search)
                    || item.id.toLowerCase().contains(search);

            boolean matchesCategory =
                    category.equals("All")
                    || item.category.equals(category);

            if (matchesSearch && matchesCategory) {

                menuCardsPanel.add(createMenuCard(item));
                count++;
            }
        }

        if (count == 0) {
            JLabel empty = new JLabel(
                    "No menu items found.",
                    SwingConstants.CENTER);
            empty.setFont(new Font("Arial", Font.PLAIN, 16));
            menuCardsPanel.add(empty);
        }

        menuCardsPanel.revalidate();
        menuCardsPanel.repaint();
    }

    // ===== INDIVIDUAL MENU CARD =====
    private JPanel createMenuCard(MenuItem item) {

        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(WHITE);
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 225, 225)),
                        new EmptyBorder(13, 13, 13, 13)));

        JPanel details = new JPanel();
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        details.setBackground(WHITE);

        JLabel category = new JLabel(
                item.category.toUpperCase() + "  |  " + item.id);
        category.setFont(new Font("Arial", Font.BOLD, 10));
        category.setForeground(ORANGE);

        JLabel name = new JLabel(item.name);
        name.setFont(new Font("Arial", Font.BOLD, 17));
        name.setForeground(NAVY);

        JLabel description = new JLabel(
                "<html><body style='width:150px'>"
                + item.description + "</body></html>");
        description.setFont(new Font("Arial", Font.PLAIN, 11));
        description.setForeground(GREY);

        JLabel price = new JLabel(
                String.format("RM %.2f", item.price));
        price.setFont(new Font("Arial", Font.BOLD, 16));
        price.setForeground(GREEN);

        details.add(category);
        details.add(Box.createVerticalStrut(8));
        details.add(name);
        details.add(Box.createVerticalStrut(5));
        details.add(description);
        details.add(Box.createVerticalStrut(10));
        details.add(price);

        JButton addButton = new JButton("+ ADD");
        addButton.setFont(new Font("Arial", Font.BOLD, 12));
        addButton.setForeground(WHITE);
        addButton.setBackground(NAVY);
        addButton.setFocusPainted(false);
        addButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        addButton.addActionListener(e -> addToCart(item));

        card.add(details, BorderLayout.CENTER);
        card.add(addButton, BorderLayout.SOUTH);

        return card;
    }

    // ===== CART SECTION =====
    private JPanel createCartSection() {

        JPanel cartPanel = new JPanel(new BorderLayout(0, 12));
        cartPanel.setBackground(WHITE);
        cartPanel.setPreferredSize(new Dimension(420, 0));
        cartPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 225, 225)),
                        new EmptyBorder(18, 18, 18, 18)));

        JLabel heading = new JLabel("YOUR ORDER");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(NAVY);

        itemCountLabel = new JLabel("0 items");
        itemCountLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        itemCountLabel.setForeground(GREY);

        JPanel cartHeading = new JPanel(new BorderLayout());
        cartHeading.setBackground(WHITE);
        cartHeading.add(heading, BorderLayout.NORTH);
        cartHeading.add(itemCountLabel, BorderLayout.SOUTH);

        String[] columns = {
            "Item", "Qty", "Price", "Subtotal"
        };

        cartModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        cartTable = new JTable(cartModel);
        cartTable.setFont(new Font("Arial", Font.PLAIN, 12));
        cartTable.setRowHeight(35);
        cartTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);
        cartTable.setGridColor(new Color(235, 235, 235));
        cartTable.setShowVerticalLines(false);

        cartTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12));
        cartTable.getTableHeader().setBackground(
                new Color(242, 243, 245));
        cartTable.getTableHeader().setForeground(NAVY);
        cartTable.getTableHeader().setPreferredSize(
                new Dimension(0, 35));

        JScrollPane tableScroll = new JScrollPane(cartTable);
        tableScroll.setBorder(
                BorderFactory.createLineBorder(
                        new Color(230, 230, 230)));

        JButton removeButton = createButton(
                "Remove Selected", RED);

        JButton clearButton = createButton(
                "Clear Order", new Color(110, 115, 125));

        removeButton.addActionListener(e -> removeSelectedItem());
        clearButton.addActionListener(e -> clearOrder());

        JPanel actionPanel = new JPanel(new GridLayout(1, 2, 8, 0));
        actionPanel.setBackground(WHITE);
        actionPanel.add(removeButton);
        actionPanel.add(clearButton);

        JPanel totalsPanel = new JPanel();
        totalsPanel.setLayout(new BoxLayout(
                totalsPanel, BoxLayout.Y_AXIS));
        totalsPanel.setBackground(WHITE);
        totalsPanel.setBorder(
                new EmptyBorder(12, 0, 5, 0));

        subtotalLabel = new JLabel("Subtotal: RM 0.00");
        subtotalLabel.setFont(
                new Font("Arial", Font.PLAIN, 15));
        subtotalLabel.setForeground(TEXT);

        totalLabel = new JLabel("TOTAL: RM 0.00");
        totalLabel.setFont(
                new Font("Arial", Font.BOLD, 23));
        totalLabel.setForeground(GREEN);

        totalsPanel.add(subtotalLabel);
        totalsPanel.add(Box.createVerticalStrut(12));
        totalsPanel.add(totalLabel);

        JButton recommendButton = createButton(
                "Food Recommendation", ORANGE);

        JButton placeButton = createButton(
                "PLACE ORDER", GREEN);

        recommendButton.addActionListener(
                e -> recommendFood());

        placeButton.addActionListener(
                e -> placeOrder());

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(
                bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(WHITE);

        bottomPanel.add(actionPanel);
        bottomPanel.add(totalsPanel);
        bottomPanel.add(recommendButton);
        bottomPanel.add(Box.createVerticalStrut(8));
        bottomPanel.add(placeButton);

        cartPanel.add(cartHeading, BorderLayout.NORTH);
        cartPanel.add(tableScroll, BorderLayout.CENTER);
        cartPanel.add(bottomPanel, BorderLayout.SOUTH);

        return cartPanel;
    }

    // ===== BUTTON DESIGN =====
   
private JButton createButton(String text, Color color) {

    JButton button = new JButton(text);

    button.setFont(new Font("Arial", Font.BOLD, 13));
    button.setForeground(Color.BLACK);
    button.setBackground(color);
    button.setFocusPainted(false);
    button.setBorder(new EmptyBorder(11, 12, 11, 12));
    button.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

    return button;
}


    // ===== ADD ITEM TO CART =====
    private void addToCart(MenuItem item) {

        if (cart.containsKey(item.id)) {
            cart.get(item.id).quantity++;
        } else {
            cart.put(item.id, new CartItem(item, 1));
        }

        refreshCart();
    }

    // ===== REMOVE SELECTED ITEM =====
    private void removeSelectedItem() {

        int selectedRow = cartTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select an item to remove.");
            return;
        }

        String selectedName = cartModel.getValueAt(
                selectedRow, 0).toString();

        for (String id : new ArrayList<>(cart.keySet())) {
            if (cart.get(id).item.name.equals(selectedName)) {
                cart.remove(id);
                break;
            }
        }

        refreshCart();
    }

    // ===== CLEAR ORDER =====
    private void clearOrder() {

        if (cart.isEmpty()) return;

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to clear your order?",
                "Clear Order",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            cart.clear();
            refreshCart();
        }
    }

    // ===== UPDATE CART AND TOTAL =====
    private void refreshCart() {

        if (cartModel == null) return;

        cartModel.setRowCount(0);

        double subtotal = 0;
        int totalItems = 0;

        for (CartItem cartItem : cart.values()) {

            MenuItem item = cartItem.item;
            double lineTotal = cartItem.getSubtotal();

            subtotal += lineTotal;
            totalItems += cartItem.quantity;

            cartModel.addRow(new Object[]{
                item.name,
                cartItem.quantity,
                String.format("RM %.2f", item.price),
                String.format("RM %.2f", lineTotal)
            });
        }

        subtotalLabel.setText(
                String.format("Subtotal: RM %.2f", subtotal));

        totalLabel.setText(
                String.format("TOTAL: RM %.2f", subtotal));

        itemCountLabel.setText(
                totalItems + (totalItems == 1 ? " item" : " items"));
    }

    // ===== FOOD RECOMMENDATION =====
    private void recommendFood() {

        List<MenuItem> foods = new ArrayList<>();

        for (MenuItem item : menu) {
            if (item.category.equals("Food")) {
                foods.add(item);
            }
        }

        Random random = new Random();
        MenuItem recommendation = foods.get(
                random.nextInt(foods.size()));

        JOptionPane.showMessageDialog(
                this,
                "Today's recommendation!\n\n"
                + recommendation.name
                + "\n"
                + recommendation.description
                + "\n\nPrice: RM "
                + String.format("%.2f", recommendation.price),
                "Chef's Recommendation",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ===== PLACE ORDER =====
    private void placeOrder() {

        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Your order is empty!");
            return;
        }

        StringBuilder receipt = new StringBuilder();

        double total = 0;

        String date = new SimpleDateFormat(
                "dd/MM/yyyy HH:mm:ss").format(new Date());

        receipt.append("================================\n");
        receipt.append("          CAMPUS CAFE\n");
        receipt.append("       CUSTOMER RECEIPT\n");
        receipt.append("================================\n");
        receipt.append("Date: ").append(date).append("\n");
        receipt.append("--------------------------------\n");

        for (CartItem cartItem : cart.values()) {

            MenuItem item = cartItem.item;
            double amount = cartItem.getSubtotal();

            total += amount;

            receipt.append(item.name)
                    .append("\n");

            receipt.append(cartItem.quantity)
                    .append(" x RM ")
                    .append(String.format("%.2f", item.price))
                    .append(" = RM ")
                    .append(String.format("%.2f", amount))
                    .append("\n\n");
        }

        receipt.append("--------------------------------\n");
        receipt.append("TOTAL: RM ")
                .append(String.format("%.2f", total))
                .append("\n");
        receipt.append("================================\n");
        receipt.append("       THANK YOU!\n");
        receipt.append("       ENJOY YOUR MEAL!\n");
        receipt.append("================================\n");

        // SAVE RECEIPT TO TEXT FILE
        try {

            File directory = new File("receipts");

            if (!directory.exists()) {
                directory.mkdirs();
            }

            String filename = "receipt_"
                    + new SimpleDateFormat("yyyyMMdd_HHmmss")
                    .format(new Date()) + ".txt";

            File receiptFile = new File(directory, filename);

            try (PrintWriter writer =
                    new PrintWriter(new FileWriter(receiptFile))) {

                writer.print(receipt.toString());
            }

            JTextArea receiptArea = new JTextArea(
                    receipt.toString());

            receiptArea.setEditable(false);
            receiptArea.setFont(
                    new Font("Monospaced", Font.PLAIN, 13));
            receiptArea.setBackground(WHITE);
            receiptArea.setBorder(
                    new EmptyBorder(15, 15, 15, 15));

            JOptionPane.showMessageDialog(
                    this,
                    new JScrollPane(receiptArea),
                    "Order Successful",
                    JOptionPane.INFORMATION_MESSAGE);

            cart.clear();
            refreshCart();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save receipt: " + e.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== FOOTER =====
    private JPanel createFooter() {

        JPanel footer = new JPanel(new FlowLayout(
                FlowLayout.CENTER));

        footer.setBackground(CREAM);
        footer.setBorder(new EmptyBorder(3, 0, 8, 0));

        JLabel text = new JLabel(
                "Campus Café  |  Fresh Food, Happy Students!");

        text.setFont(new Font("Arial", Font.ITALIC, 12));
        text.setForeground(GREY);

        footer.add(text);

        return footer;
    }

    // ===== MAIN METHOD =====
    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Use default Swing appearance.
        }

        SwingUtilities.invokeLater(() -> {

            OrderingGUI gui = new OrderingGUI();
            gui.setVisible(true);

        });
    }
}




