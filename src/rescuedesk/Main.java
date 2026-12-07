
package rescuedesk;

import javax.swing.SwingUtilities;
import rescuedesk.ui.Dashboard;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Dashboard();
        });

    }
}
