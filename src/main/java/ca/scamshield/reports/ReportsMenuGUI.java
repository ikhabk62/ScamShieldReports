/*
 * ReportsMenuGUI.java
 * Rev 2.0
 * 28/11/2026
 * @author Inès Khabkhabi - x25116169@student.ncirl.ie
 *
 * First screen of the Scam Reports section, opened from the main menu.
 * Shows how many reports are saved and opens the two forms of the section:
 * Submit Report and View & Search Reports.
 */
package ca.scamshield.reports;

import ca.scamshield.MainMenu;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class ReportsMenuGUI extends JFrame {

    private JButton btnSubmitReport;
    private JButton btnViewReports;
    private JButton btnBack;
    private JLabel lblSummary;

    public ReportsMenuGUI() {
        ReportsStyle.setUpFrame(this, "Scam Reports");
        initComponents();
        showSummary();
    }

    private void initComponents() {
        add(ReportsStyle.createHeader("Scam Reports", "Report scams and warn others"), BorderLayout.NORTH);

        // ---------- summary of the saved reports ----------
        lblSummary = ReportsStyle.createLabel("");

        // ---------- the menu buttons ----------
        btnSubmitReport = ReportsStyle.createMenuButton("Submit a Report", "Report a new scam you have seen");
        btnViewReports = ReportsStyle.createMenuButton("View & Search Reports",
                "See every report with its risk level, search or delete");
        btnBack = ReportsStyle.createButton("Back to Main Menu");

        JPanel column = ReportsStyle.transparentPanel();
        column.setLayout(new GridLayout(0, 1, 0, 14));
        column.add(lblSummary);
        column.add(btnSubmitReport);
        column.add(btnViewReports);

        JPanel backRow = ReportsStyle.transparentPanel();
        backRow.setLayout(new FlowLayout(FlowLayout.CENTER));
        backRow.add(btnBack);
        column.add(backRow);

        JPanel centre = ReportsStyle.transparentPanel();
        centre.setLayout(new GridBagLayout());          // GridBagLayout centres the column
        centre.add(column);
        add(centre, BorderLayout.CENTER);

        add(ReportsStyle.createFooter("Menu"), BorderLayout.SOUTH);

        // ---------- what each button does ----------
        btnSubmitReport.addActionListener(e -> openSubmitReport());
        btnViewReports.addActionListener(e -> openViewReports());
        btnBack.addActionListener(e -> backToMainMenu());
    }

    /** Loads the saved reports and shows how many there are and how many are high risk. */
    private void showSummary() {
        ReportList reportList = new ReportList();
        reportList.loadFromFile();
        int total = reportList.getAllReports().size();
        lblSummary.setText("<html>Reports saved: <b>" + total + "</b>&nbsp;&nbsp;&nbsp;High risk: <b>"
                + reportList.countHighRisk() + "</b></html>");
    }

    private void openSubmitReport() {
        new SubmitReportGUI().setVisible(true);
        dispose();                                       // close this window
    }

    private void openViewReports() {
        new ViewReportsGUI().setVisible(true);
        dispose();
    }

    private void backToMainMenu() {
        new MainMenu().setVisible(true);
        dispose();
    }

    /** Lets you run this screen on its own while testing (right-click > Run File). */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ReportsMenuGUI().setVisible(true));
    }
}
