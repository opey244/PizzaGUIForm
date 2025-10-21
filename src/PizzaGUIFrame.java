import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PizzaGUIFrame extends JFrame {

    private ButtonGroup crustTypeGroup;
    private JComboBox<String> pizzaSizeComboBox;
    private JCheckBox cb1, cb2, cb3, cb4, cb5, cb6;
    private JTextArea receiptArea;
    private JRadioButton thinCrust, regularCrust, deepDishCrust;

    public PizzaGUIFrame() {

        setTitle("Pizza GUI");
        setLayout(new BorderLayout(5,5));

        setSize(500, 500);

        setResizable(false);


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pizzaOptionPanel();
        textPanel();
        buttonPanel();
        setVisible(true);




    }
    public void pizzaOptionPanel() {

        JPanel pizzaOptionPanel = new JPanel();
        pizzaOptionPanel.setLayout(new BorderLayout(10, 10)); // main panel


        // --- Crust + Size Panel ---
        JPanel crustSizePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));

        // Crust Panel (stacked radio buttons)
        JPanel pizzaCrustPanel = new JPanel();
        pizzaCrustPanel.setLayout(new BoxLayout(pizzaCrustPanel, BoxLayout.Y_AXIS));
        pizzaCrustPanel.setBorder(BorderFactory.createTitledBorder("Crust Type"));

        thinCrust = new JRadioButton("Thin");
        regularCrust = new JRadioButton("Regular");
        deepDishCrust = new JRadioButton("Deep-Dish");

        //set default button
        regularCrust.setSelected(true);

        crustTypeGroup = new ButtonGroup();
        crustTypeGroup.add(thinCrust);
        crustTypeGroup.add(regularCrust);
        crustTypeGroup.add(deepDishCrust);

        pizzaCrustPanel.add(thinCrust);
        pizzaCrustPanel.add(regularCrust);
        pizzaCrustPanel.add(deepDishCrust);

        // Size Panel (combo box with label)
        JPanel sizePanel = new JPanel();
        sizePanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 5));
        sizePanel.setBorder(BorderFactory.createTitledBorder("Pizza Size"));

        JLabel pizzaSizeLabel = new JLabel("Size:");
        String[] pizzaSizes = { "Small", "Medium", "Large", "Super" };
        pizzaSizeComboBox = new JComboBox<>(pizzaSizes);

        sizePanel.add(pizzaSizeLabel);
        sizePanel.add(pizzaSizeComboBox);

        // Add crust and size panels side by side
        crustSizePanel.add(pizzaCrustPanel);
        crustSizePanel.add(sizePanel);






        // --- Toppings Panel ---
        JPanel toppingsPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        toppingsPanel.setBorder(BorderFactory.createTitledBorder("Toppings"));

        cb1 = new JCheckBox("Pepperoni");
        cb2 = new JCheckBox("Pineapple");
        cb3 = new JCheckBox("Eyeball");
        cb4 = new JCheckBox("Dirt");
        cb5 = new JCheckBox("Spider");
        cb6 = new JCheckBox("Pumpkin");

        toppingsPanel.add(cb1);
        toppingsPanel.add(cb2);
        toppingsPanel.add(cb3);
        toppingsPanel.add(cb4);
        toppingsPanel.add(cb5);
        toppingsPanel.add(cb6);

        // Add sub-panels to main panel
        pizzaOptionPanel.add(crustSizePanel, BorderLayout.NORTH);
        pizzaOptionPanel.add(toppingsPanel, BorderLayout.CENTER);

        add(pizzaOptionPanel, BorderLayout.NORTH);
    }

    public void textPanel() {
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BorderLayout(10, 10));

        receiptArea = new JTextArea(10, 15);

        receiptArea.setLineWrap(true);
        receiptArea.setWrapStyleWord(true);
        receiptArea.setFont(new Font("Courier New", Font.PLAIN, 15));
        receiptArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(receiptArea,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        textPanel.add(scrollPane, BorderLayout.NORTH);
        add(textPanel, BorderLayout.CENTER);

    }

    public void buttonPanel() {
        // --- Button Panel ---
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1,3,5,5));

        JButton orderButton = new JButton("Order");
        orderButton.addActionListener( new ButtonListener(this));


        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener( new ButtonListener(this));

        JButton quitButton = new JButton("Quit");
        quitButton.addActionListener( new ButtonListener(this));

        quitButton.setActionCommand("QUIT");
        orderButton.setActionCommand("ORDER");
        resetButton.setActionCommand("RESET");


        panel.add(orderButton);
        panel.add(resetButton);
        panel.add(quitButton);


        add(panel, BorderLayout.SOUTH);
    }
    public void resetSelections() {
        crustTypeGroup.clearSelection();
        pizzaSizeComboBox.setSelectedIndex(0);
        cb1.setSelected(false);
        cb2.setSelected(false);
        cb3.setSelected(false);
        cb4.setSelected(false);
        cb5.setSelected(false);
        cb6.setSelected(false);
        receiptArea.setText("");
    }


    public void generateReceipt() {

        double sizePrice = 5.0;
        // Get selected crust
        String crust = thinCrust.isSelected() ? "Thin" :
                regularCrust.isSelected() ? "Regular" : "Deep-Dish";

        // Get selected size
        String size = (String) pizzaSizeComboBox.getSelectedItem();


        switch (size) {
            case "Small":
                sizePrice = 8;
                break;
            case "Medium":
                sizePrice = 12;
                break;
            case "Large":
                sizePrice = 16;
                break;
            case "Super":
                sizePrice = 20;
                break;
        }

        // Collect toppings
        ArrayList<String> selectedToppings = new ArrayList<>();
        if (cb1.isSelected()) selectedToppings.add("Pepperoni");
        if (cb2.isSelected()) selectedToppings.add("Pineapple");
        if (cb3.isSelected()) selectedToppings.add("Eyeball");
        if (cb4.isSelected()) selectedToppings.add("Dirt");
        if (cb5.isSelected()) selectedToppings.add("Spider");
        if (cb6.isSelected()) selectedToppings.add("Pumpkin");

        StringBuilder toppingsText = new StringBuilder();
        double toppingPrice = 1.0;
        double totalToppingPrice = 0;
        for (String topping : selectedToppings) {
            // %-20s = left-align string in 20 chars
            // $%.2f = 2 decimal price
            totalToppingPrice ++;
            toppingsText.append(String.format("%-20s $%.2f\n", topping, toppingPrice));
        }




        double subTotal =  sizePrice + totalToppingPrice;
        double tax = subTotal * 0.07;  // 7% tax
        double total = subTotal + tax;



        // Build receipt string
        String receiptText =
                "=========================================\n" +
                        "Type of Crust & Size: " + crust + " & " + size + "\t$" + String.format("%.2f", sizePrice) + "\n" +
                        "Ingredients: \n" + toppingsText +   "\n\n" +
                        "Sub-total:\t\t$" + String.format("%.2f", subTotal) + "\n" +
                        "Tax:\t\t\t$" + String.format("%.2f", tax) + "\n" +
                        "---------------------------------------------------------------------\n" +
                        "Total:\t\t\t$" + String.format("%.2f", total) + "\n" +
                        "=========================================\n";

        // Display in text area
        receiptArea.setText(receiptText);
    }


}