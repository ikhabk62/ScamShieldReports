/*
 * ScamShieldApp.java
 * Rev 1.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * The single app class that launches the project (the class the Play button runs).
 */
package ca.scamshield;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class ScamShieldApp {

    public static void main(String[] args) {
        UIManager.put("swing.boldMetal", Boolean.FALSE);   // same plain fonts as the group project
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}
