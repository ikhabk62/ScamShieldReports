/*
 * MainMenu.java
 * Rev 2.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * Landing page of my individual Checkpoint 3 project. In the group project
 * the group's main menu (MainMenuFrame) links to all three sections.
 */
package ca.scamshield;

import ca.scamshield.reports.ReportsMenuGUI;
import ca.scamshield.reports.ReportsStyle;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MainMenu extends JFrame {

    private JButton btnReports;
    private JButton btnExit;

    public MainMenu() {
        ReportsStyle.setUpFrame(this, "Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);     // closing the main menu ends the app
        initComponents();
    }

    private void initComponents() {
        JPanel content = ReportsStyle.transparentPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel logo = ReportsStyle.createLogo(110);
        JLabel subtitle = new JLabel("Recognise, report and recover from online scams", SwingConstants.CENTER);
        subtitle.setFont(ReportsStyle.LABEL_FONT);
        subtitle.setForeground(ReportsStyle.GREY);

        btnReports = ReportsStyle.createMenuButton("Scam Reports", "Report a scam and warn others");
        btnExit = ReportsStyle.createButton("Exit");

        JPanel exitRow = ReportsStyle.transparentPanel();
        exitRow.setLayout(new FlowLayout(FlowLayout.CENTER));
        exitRow.add(btnExit);

        for (Component c : new Component[]{logo, subtitle, btnReports, exitRow}) {
            ((javax.swing.JComponent) c).setAlignmentX(Component.CENTER_ALIGNMENT);
        }
        content.add(logo);
        content.add(Box.createVerticalStrut(6));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(40));
        content.add(btnReports);
        content.add(Box.createVerticalStrut(16));
        content.add(exitRow);

        JPanel centre = ReportsStyle.transparentPanel();
        centre.setLayout(new GridBagLayout());
        centre.add(content);
        add(centre, BorderLayout.CENTER);
        add(ReportsStyle.createFooter("Main Menu"), BorderLayout.SOUTH);

        btnReports.addActionListener(e -> {
            new ReportsMenuGUI().setVisible(true);
            dispose();
        });
        btnExit.addActionListener(e -> System.exit(0));
    }
}
