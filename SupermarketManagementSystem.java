import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Product Class
class GroceryProduct {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public GroceryProduct(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}

// Main GUI Class
public class SupermarketManagementSystem extends JFrame implements ActionListener {

    JTextField idField, priceField, quantityField;
    JComboBox<String> productCombo;
    JTextArea outputArea;

    GroceryProduct[] products = new GroceryProduct[100];
    int count = 0;

    // Product Names
    String[] productNames = {
            "Rice", "Sugar", "Salt", "Oil", "Milk",
            "Bread", "Eggs", "Butter", "Cheese", "Tea",
            "Coffee", "Soap", "Shampoo", "Toothpaste", "Biscuit",
            "Chocolate", "Juice", "Noodles", "Chicken", "Fish",
            "Apple", "Banana", "Orange", "Mango", "Potato",
            "Onion", "Tomato", "Carrot", "Cabbage", "Spinach",
            "Detergent", "Tissue", "Water", "Ice Cream", "Yogurt",
            "Cookies", "Cake", "Jam", "Honey", "Ketchup",
            "Chips", "Soft Drink", "Pasta", "Flour", "Lentils",
            "Garlic", "Ginger", "Pepper", "Cornflakes", "Green Tea"
    };

    // Product Prices (same order as names)
    double[] prices = {
            70, 120, 30, 150, 90,
            60, 12, 180, 200, 160,
            250, 50, 140, 80, 40,
            100, 120, 130, 220, 300,
            180, 60, 70, 200, 50,
            40, 45, 55, 35, 60,
            90, 20, 25, 150, 110,
            80, 120, 95, 300, 160,
            50, 45, 140, 110, 130,
            200, 90, 150, 120, 140
    };

    public SupermarketManagementSystem() {

        setTitle("Supermarket Management System");
        setSize(750, 750);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ID
        add(new JLabel("Product ID:"));
        idField = new JTextField(10);
        add(idField);

        // Product Dropdown
        add(new JLabel("Product Name:"));
        productCombo = new JComboBox<>(productNames);
        productCombo.setPreferredSize(new Dimension(180, 25));
        add(productCombo);

        // Price (auto fill)
        add(new JLabel("Price:"));
        priceField = new JTextField(10);
        priceField.setEditable(false); // user can't edit price
        add(priceField);

        // Quantity
        add(new JLabel("Quantity:"));
        quantityField = new JTextField(10);
        add(quantityField);

        // Buttons
        String[] buttons = {"Add", "Search", "Update", "Delete", "Display"};

        for (String text : buttons) {
            JButton btn = new JButton(text);

            if (text.equals("Add"))
                btn.setBackground(new Color(0, 153, 76));
            else if (text.equals("Delete"))
                btn.setBackground(Color.RED);
            else if (text.equals("Update"))
                btn.setBackground(Color.ORANGE);
            else if (text.equals("Search"))
                btn.setBackground(Color.CYAN);
            else
                btn.setBackground(Color.LIGHT_GRAY);

            btn.setForeground(Color.BLACK);
            btn.setOpaque(true);
            btn.setBorderPainted(false);

            btn.addActionListener(this);
            add(btn);
        }

        // Output
        outputArea = new JTextArea(18, 60);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea));

        // Auto price update when product selected
        productCombo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int index = productCombo.getSelectedIndex();
                priceField.setText(String.valueOf(prices[index]));
            }
        });

        // default price show
        priceField.setText(String.valueOf(prices[0]));

       
	   setVisible(true);
		setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent e) {

        String cmd = e.getActionCommand();

        int id = 0, quantity = 0;
        String name = (String) productCombo.getSelectedItem();
        double price = prices[productCombo.getSelectedIndex()];

        try {
            if (!idField.getText().isEmpty())
                id = Integer.parseInt(idField.getText());

            if (!quantityField.getText().isEmpty())
                quantity = Integer.parseInt(quantityField.getText());

        } catch (Exception ex) {
            outputArea.setText("Invalid Input!");
            return;
        }

        // ADD
        if (cmd.equals("Add")) {
            if (count < products.length) {
                products[count] = new GroceryProduct(id, name, price, quantity);
                count++;
                outputArea.setText("Product Added Successfully!");
            } else {
                outputArea.setText("Inventory Full!");
            }
        }

        // SEARCH
        else if (cmd.equals("Search")) {
            boolean found = false;

            for (int i = 0; i < count; i++) {
                if (products[i].getId() == id) {
                    outputArea.setText(
                            "Found Product\n\n" +
                                    "ID: " + products[i].getId() + "\n" +
                                    "Name: " + products[i].getName() + "\n" +
                                    "Price: " + products[i].getPrice() + "\n" +
                                    "Quantity: " + products[i].getQuantity()
                    );
                    found = true;
                    break;
                }
            }

            if (!found)
                outputArea.setText("Product Not Found!");
        }

        // UPDATE
        else if (cmd.equals("Update")) {
            boolean found = false;

            for (int i = 0; i < count; i++) {
                if (products[i].getId() == id) {

                    products[i].setQuantity(quantity);
                    products[i].setPrice(price);

                    outputArea.setText("Product Updated!");
                    found = true;
                    break;
                }
            }

            if (!found)
                outputArea.setText("Product Not Found!");
        }

        // DELETE
        else if (cmd.equals("Delete")) {
            boolean found = false;

            for (int i = 0; i < count; i++) {
                if (products[i].getId() == id) {

                    for (int j = i; j < count - 1; j++) {
                        products[j] = products[j + 1];
                    }

                    count--;
                    outputArea.setText("Product Deleted!");
                    found = true;
                    break;
                }
            }

            if (!found)
                outputArea.setText("Product Not Found!");
        }

        // DISPLAY
        else if (cmd.equals("Display")) {

            String data = "===== PRODUCT LIST =====\n\n";

            for (int i = 0; i < count; i++) {
                data += "ID: " + products[i].getId()
                        + " | Name: " + products[i].getName()
                        + " | Price: " + products[i].getPrice()
                        + " | Qty: " + products[i].getQuantity()
                        + "\n";
            }

            outputArea.setText(data);
        }                       
    }
}