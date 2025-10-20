/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopa2;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;

public class ThemeManager {

    private static final List<ThemedFrame> registeredFrames = new ArrayList<>();
    private static String currentTheme = "normal"; // default

    public static void register(ThemedFrame frame) {
        if (!registeredFrames.contains(frame)) {
            registeredFrames.add(frame);
        }
        frame.applyTheme(currentTheme); // <-- always apply the current theme!
    }

    public static void setTheme(String theme) {
        currentTheme = theme;
        for (ThemedFrame frame : registeredFrames) {
            frame.applyTheme(theme);
            if (frame instanceof JFrame f) {
                f.revalidate();
                f.repaint();
            }
        }
    }

    public static String getCurrentTheme() {
        return currentTheme;
    }
    public static void applyThemeToAll(String theme) {
        currentTheme = theme;
        for (ThemedFrame frame : registeredFrames) {
            frame.applyTheme(theme);
        }
    }
}
