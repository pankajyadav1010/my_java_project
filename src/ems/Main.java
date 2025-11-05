package ems;

public class Main {
    public static void main(String[] args) {
        // Use SwingUtilities to ensure GUI runs on the Event Dispatch Thread
        javax.swing.SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
