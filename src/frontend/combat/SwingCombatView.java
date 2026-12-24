package frontend.combat;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class SwingCombatView {

    private JFrame window; 
    
    public SwingCombatView() {
        
        SwingUtilities.invokeLater(() -> { //mette in coda su un altro thread le operazioni al suo interno
            window = new JFrame("RomPiGhiaccio - Combat");
            window.setSize(800, 500);
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setVisible(true);
        });
    }
}
