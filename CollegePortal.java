import ui.LoginWindow;
import util.PortalData;

import javax.swing.SwingUtilities;

public class CollegePortal {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PortalData data = new PortalData();
            LoginWindow loginWindow = new LoginWindow(data);
            loginWindow.setVisible(true);
        });
    }
}
