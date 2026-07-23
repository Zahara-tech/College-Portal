package ui;

import javax.swing.*;
import java.awt.*;

public class Theme {

    public static final Color PRIMARY_BLUE = new Color(33, 150, 243);
    public static final Color DARK_BLUE = new Color(21, 101, 192);
    public static final Color BACKGROUND = new Color(240, 248, 255);

    public static final Font TITLE_FONT =
            new Font("SansSerif", Font.BOLD, 22);

    public static final Font NORMAL_FONT =
            new Font("SansSerif", Font.PLAIN, 16);

    public static void applyBackground(Container container) {

        if (container == null)
            return;

        container.setBackground(BACKGROUND);

        if (container instanceof JPanel)
            ((JPanel) container).setOpaque(true);

        for (Component component : container.getComponents()) {

            if (component instanceof Container)
                applyBackground((Container) component);

        }

    }

    public static void styleButton(JButton button, Color color) {

        button.setFont(NORMAL_FONT);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

    }

}