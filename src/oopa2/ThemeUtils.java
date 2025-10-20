/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopa2;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author 50050809
 */

public class ThemeUtils {

    public static void applyTheme(Container container,
                                  Color buttonBG, Color buttonFG,
                                  Color labelFG,
                                  Color textFieldBG, Color textFieldFG,
                                  Color panelBG) {

        for (Component component : container.getComponents()) {

            if (component instanceof JButton) {
                component.setBackground(buttonBG);
                component.setForeground(buttonFG);
            } else if (component instanceof JLabel) {
                component.setForeground(labelFG);
            } else if (component instanceof JTextField) {
                component.setBackground(textFieldBG);
                component.setForeground(textFieldFG);
            } else if (component instanceof JTextArea) {
                component.setBackground(textFieldBG);
                component.setForeground(textFieldFG);
            } else if (component instanceof JComboBox) {
                component.setBackground(textFieldBG);
                component.setForeground(textFieldFG);

                // Optional: style the editor of editable combo boxes
                if (((JComboBox<?>) component).isEditable()) {
                    Component editor = ((JComboBox<?>) component).getEditor().getEditorComponent();
                    if (editor != null) {
                        editor.setBackground(textFieldBG);
                        editor.setForeground(textFieldFG);
                    }
                }
            } else if (component instanceof JPanel) {
                component.setBackground(panelBG);
            }

            // Recurse into nested containers
            if (component instanceof Container) {
                applyTheme((Container) component,
                        buttonBG, buttonFG,
                        labelFG,
                        textFieldBG, textFieldFG,
                        panelBG);
            }
        }
    }
    public static void resetTheme(Container container) {
        SwingUtilities.updateComponentTreeUI(container);
    }
}