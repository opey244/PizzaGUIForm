import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonListener implements ActionListener {
    private PizzaGUIFrame gui;

    public ButtonListener(PizzaGUIFrame gui) {
        this.gui = gui; // store reference to GUI
    }

    public void actionPerformed(ActionEvent e){

        String cmd = e.getActionCommand();
        switch(cmd) {
            case "QUIT":
                // Show confirmation dialog
                int result = JOptionPane.showConfirmDialog(
                        gui, // parent component
                        "Are you sure you want to quit?",
                        "Confirm Quit",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );
                if (result == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
                break;
            case "ORDER":
                // order logic
                gui.generateReceipt();
                break;
            case "RESET":
                gui.resetSelections();
                break;
        }


    }

}
