
package rescuedesk.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

import rescuedesk.models.*;
import rescuedesk.services.*;

public class Dashboard extends JFrame {

    private DispatchManager dispatchManager;
    private IncidentManager incidentManager;
    private ReportGenerator reportGenerator;
    private rescuedesk.utils.FileManager fileManager;

    private JLabel totalLabel;
    private JLabel pendingLabel;
    private JLabel dispatchedLabel;
    private JLabel resolvedLabel;

    private JTextField descriptionField;
    private JComboBox<String> typeBox;
    private JComboBox<String> severityBox;

    private DefaultTableModel tableModel;
    private JTable incidentTable;
    private DefaultTableModel fleetTableModel;
    private DefaultListModel<String> activityListModel;
    private JList<String> activityList;


    private int nextIncidentId = 1001;


public Dashboard() {

    // Initialize managers
    dispatchManager = new DispatchManager();
    incidentManager = new IncidentManager();
    reportGenerator = new ReportGenerator();

    // Initialize FileManager
    fileManager = new rescuedesk.utils.FileManager();

    // Add demonstration emergency units
    dispatchManager.addUnit(
        new Ambulance("AMB-101", "Mysuru")
    );

    dispatchManager.addUnit(
        new FireEngine("FIR-201", "Mysuru")
    );

    dispatchManager.addUnit(
        new PoliceUnit("POL-301", "Mysuru")
    );

    // Restore previously saved incidents
    fileManager.loadIncidents(
        incidentManager,
        dispatchManager
    );

    // Continue incident numbering after the highest saved ID
    for (Incident incident : incidentManager.getIncidents()) {

        if (incident.getIncidentId() >= nextIncidentId) {
            nextIncidentId = incident.getIncidentId() + 1;
        }
    }

    // Configure window
    setTitle("RESCUEDESK - Emergency Control Center");
    setSize(1100, 750);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setMinimumSize(new Dimension(900, 650));

    // Create dashboard components
    createHeader();
    createDashboard();

    // Activity logs
    logActivity("RESCUEDESK control center initialized.");
    logActivity("Emergency fleet loaded successfully.");

    setVisible(true);
}


    // HEADER
    private void createHeader() {

        JPanel header = new JPanel();

        header.setBackground(new Color(30, 58, 95));
        header.setPreferredSize(new Dimension(1100, 75));

        JLabel title = new JLabel(
            "RESCUEDESK | Emergency Control Center"
        );

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        header.add(title);

        add(header, BorderLayout.NORTH);
    }

    // MAIN DASHBOARD
    private void createDashboard() {

        JPanel panel = new JPanel(new BorderLayout(15, 20));

        panel.setBackground(new Color(245, 247, 250));

        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // WELCOME TITLE
        JLabel welcome = new JLabel(
            "Emergency Response Overview"
        );

        welcome.setFont(new Font("Arial", Font.BOLD, 24));
        welcome.setForeground(new Color(40, 50, 65));

        // STATISTICS CARDS
        JPanel cards = new JPanel(
            new GridLayout(1, 4, 15, 15)
        );

        cards.setBackground(new Color(245, 247, 250));
        cards.setPreferredSize(new Dimension(900, 145));

        totalLabel = new JLabel("0", SwingConstants.CENTER);
        pendingLabel = new JLabel("0", SwingConstants.CENTER);
        dispatchedLabel = new JLabel("0", SwingConstants.CENTER);
        resolvedLabel = new JLabel("0", SwingConstants.CENTER);

        cards.add(createCard("Total Incidents", totalLabel));
        cards.add(createCard("Pending", pendingLabel));
        cards.add(createCard("Dispatched", dispatchedLabel));
        cards.add(createCard("Resolved", resolvedLabel));

        // TOP SECTION
        JPanel topSection = new JPanel(
            new BorderLayout(10, 15)
        );

        topSection.setBackground(new Color(245, 247, 250));

        topSection.add(welcome, BorderLayout.NORTH);
        topSection.add(cards, BorderLayout.CENTER);

        // LOWER SECTION
        JPanel lowerSection = new JPanel(
            new BorderLayout(15, 15)
        );

        lowerSection.setBackground(new Color(245, 247, 250));

        lowerSection.add(
	    createIncidentForm(),
	    BorderLayout.WEST
	);

	JTabbedPane tabs = new JTabbedPane();

	tabs.addTab(
	    "Incident Records",
	    createIncidentTable()
	);

	tabs.addTab(
	    "Emergency Fleet",
	    createFleetTable()
	);
	tabs.addTab(
		    "Activity Log",
		    createActivityPanel()
		);

	lowerSection.add(
	    tabs,
	    BorderLayout.CENTER
	);

        panel.add(topSection, BorderLayout.NORTH);
        panel.add(lowerSection, BorderLayout.CENTER);

        add(panel, BorderLayout.CENTER);

        refreshStatistics();
        refreshFleetTable();
        refreshIncidentTable();
    }

    // CREATE STATISTICS CARD
    private JPanel createCard(
            String title,
            JLabel valueLabel) {

        JPanel card = new JPanel(
            new BorderLayout(5, 15)
        );

        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 225, 230)
                ),
                BorderFactory.createEmptyBorder(
                    15, 10, 15, 10
                )
            )
        );

        JLabel titleLabel = new JLabel(
            title, SwingConstants.CENTER
        );

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        titleLabel.setForeground(
            new Color(80, 90, 105)
        );

        valueLabel.setFont(
            new Font("Arial", Font.BOLD, 28)
        );

        valueLabel.setForeground(
            new Color(30, 58, 95)
        );

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // INCIDENT REGISTRATION FORM
    private JPanel createIncidentForm() {

        JPanel form = new JPanel(
            new GridBagLayout()
        );

        form.setBackground(Color.WHITE);

        form.setPreferredSize(new Dimension(290, 300));

        form.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 225, 230)
                ),
                BorderFactory.createEmptyBorder(
                    15, 15, 15, 15
                )
            )
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(7, 5, 7, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel heading = new JLabel("Register New Emergency");

        heading.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        form.add(heading, gbc);

        // DESCRIPTION
        gbc.gridy++;
        form.add(new JLabel("Description:"), gbc);

        descriptionField = new JTextField(18);

        gbc.gridy++;
        form.add(descriptionField, gbc);

        // EMERGENCY TYPE
        gbc.gridy++;
        form.add(new JLabel("Emergency Type:"), gbc);

        typeBox = new JComboBox<>(
            new String[] {
                "MEDICAL",
                "FIRE",
                "SECURITY"
            }
        );

        gbc.gridy++;
        form.add(typeBox, gbc);

        // SEVERITY
        gbc.gridy++;
        form.add(new JLabel("Severity:"), gbc);

        severityBox = new JComboBox<>(
            new String[] {
                "CRITICAL",
                "HIGH",
                "MEDIUM",
                "LOW"
            }
        );

        gbc.gridy++;
        form.add(severityBox, gbc);

        // REGISTER BUTTON
        JButton registerButton = new JButton(
            "Register Incident"
        );

        registerButton.setBackground(
            new Color(30, 58, 95)
        );

        registerButton.setForeground(Color.WHITE);

        registerButton.setFocusPainted(false);

        gbc.gridy++;
        gbc.insets = new Insets(18, 5, 5, 5);

        form.add(registerButton, gbc);

        registerButton.addActionListener(e -> registerIncident());

        return form;
    }

    // INCIDENT TABLE
    private JPanel createIncidentTable() {

        JPanel tablePanel = new JPanel(
            new BorderLayout(5, 10)
        );

        tablePanel.setBackground(Color.WHITE);

        tablePanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 225, 230)
                ),
                BorderFactory.createEmptyBorder(
                    12, 12, 12, 12
                )
            )
        );

        JLabel heading = new JLabel("Incident Records");

        heading.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        String[] columns = {
            "ID",
            "Description",
            "Type",
            "Severity",
            "Status",
            "Assigned Unit"
        };

        tableModel = new DefaultTableModel(
            columns, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        incidentTable = new JTable(tableModel);

        incidentTable.setRowHeight(28);

        incidentTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        incidentTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(
            incidentTable
        );

        tablePanel.add(heading, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        JButton resolveButton = new JButton(
	    "Resolve Selected Incident"
	);

	resolveButton.setBackground(new Color(30, 58, 95));
	resolveButton.setForeground(Color.WHITE);
	resolveButton.setFocusPainted(false);

	resolveButton.addActionListener(
	    e -> resolveSelectedIncident()
	);

	tablePanel.add(resolveButton, BorderLayout.SOUTH);
        return tablePanel;
    }

    // REGISTER AND DISPATCH INCIDENT

private void registerIncident() {

    String description =
        descriptionField.getText().trim();

    if (description.isEmpty()) {

        JOptionPane.showMessageDialog(
            this,
            "Please enter an incident description.",
            "Input Required",
            JOptionPane.WARNING_MESSAGE
        );

        return;
    }

    String type =
        (String) typeBox.getSelectedItem();

    String severity =
        (String) severityBox.getSelectedItem();

    Incident incident = new Incident(
        nextIncidentId++,
        description,
        type,
        severity
    );

    // 1. Register incident
    incidentManager.registerIncident(incident);

    logActivity(
        "Incident #" + incident.getIncidentId()
        + " registered: " + type
        + " | Severity: " + severity
    );

    // Automatically dispatch pending incidents
    dispatchPendingAndLog();
    fileManager.saveIncidents(
	    incidentManager.getIncidents()
	);

    // 3. Record the result
    if (incident.getStatus().equals("DISPATCHED")) {

        logActivity(
            "Incident #" + incident.getIncidentId()
            + " dispatched to "
            + incident.getAssignedUnit().getUnitId()
        );

    } else if (incident.getStatus().equals("PENDING")) {

        logActivity(
            "Incident #" + incident.getIncidentId()
            + " is waiting in the pending queue."
        );
    }

    // 4. Update dashboard
    refreshStatistics();
    refreshIncidentTable();
    refreshFleetTable();

    descriptionField.setText("");

    JOptionPane.showMessageDialog(
        this,
        "Incident registered successfully!\n"
        + "Incident ID: " + incident.getIncidentId()
        + "\nCurrent Status: " + incident.getStatus(),
        "RESCUEDESK",
        JOptionPane.INFORMATION_MESSAGE
    );
}


    // REFRESH STATISTICS
    private void refreshStatistics() {

        ArrayList<Incident> incidents =
            incidentManager.getIncidents();

        totalLabel.setText(
            String.valueOf(
                reportGenerator.getTotalIncidents(incidents)
            )
        );

        pendingLabel.setText(
            String.valueOf(
                reportGenerator.getPendingCount(incidents)
            )
        );

        dispatchedLabel.setText(
            String.valueOf(
                reportGenerator.getDispatchedCount(incidents)
            )
        );

        resolvedLabel.setText(
            String.valueOf(
                reportGenerator.getResolvedCount(incidents)
            )
        );
    }

    // REFRESH INCIDENT TABLE
    private void refreshIncidentTable() {

        tableModel.setRowCount(0);

        ArrayList<Incident> incidents =
            incidentManager.getIncidents();

        for (Incident incident : incidents) {

            String assignedUnit = "Not assigned";



            if (incident.getAssignedUnit() != null) {

                assignedUnit =
                    incident.getAssignedUnit().getUnitId();

            } else if (incident.getResolvedUnitId() != null) {

                assignedUnit =
                    "Resolved by " + incident.getResolvedUnitId();
            }

            Object[] row = {
                incident.getIncidentId(),
                incident.getDescription(),
                incident.getType(),
                incident.getSeverity(),
                incident.getStatus(),
                assignedUnit
            };

            tableModel.addRow(row);
        }
    }

private void resolveSelectedIncident() {

    int selectedRow = incidentTable.getSelectedRow();

    if (selectedRow == -1) {

        JOptionPane.showMessageDialog(
            this,
            "Please select an incident first."
        );

        return;
    }

    int incidentId = Integer.parseInt(
        tableModel.getValueAt(selectedRow, 0).toString()
    );

    Incident selectedIncident = null;

    for (Incident incident : incidentManager.getIncidents()) {

        if (incident.getIncidentId() == incidentId) {
            selectedIncident = incident;
            break;
        }
    }

    if (selectedIncident == null ||
        !selectedIncident.getStatus().equals("DISPATCHED")) {

        JOptionPane.showMessageDialog(
            this,
            "Only dispatched incidents can be resolved."
        );

        return;
    }

    // Remember the unit before it is released
    String releasedUnitId =
        selectedIncident.getAssignedUnit().getUnitId();

    // 1. Resolve the selected incident
    dispatchManager.resolveIncident(selectedIncident);

    logActivity(
        "Incident #" + incidentId + " resolved successfully."
    );

    logActivity(
        "Unit " + releasedUnitId + " released and is now AVAILABLE."
    );

    // 2. Remember which incidents were pending before retry
    ArrayList<Incident> previouslyPending =
        new ArrayList<>();

    for (Incident incident : incidentManager.getIncidents()) {

        if (incident.getStatus().equals("PENDING")) {
            previouslyPending.add(incident);
        }
    }

 // Retry pending incidents after releasing the unit
    dispatchPendingAndLog();
    fileManager.saveIncidents(
	    incidentManager.getIncidents()
	);

    // 4. Log newly dispatched pending incidents
    for (Incident incident : previouslyPending) {

        if (incident.getStatus().equals("DISPATCHED")) {

            logActivity(
                "Pending incident #" + incident.getIncidentId()
                + " automatically dispatched to "
                + incident.getAssignedUnit().getUnitId()
            );
        }
    }

    // 5. Refresh dashboard
    refreshStatistics();
    refreshIncidentTable();
    refreshFleetTable();

    JOptionPane.showMessageDialog(
        this,
        "Incident resolved successfully!"
    );
}


private JPanel createFleetTable() {

    JPanel fleetPanel = new JPanel(
        new BorderLayout(10, 10)
    );

    fleetPanel.setBackground(Color.WHITE);

    fleetPanel.setBorder(
        BorderFactory.createEmptyBorder(12, 12, 12, 12)
    );

    JLabel heading = new JLabel("Emergency Fleet Status");

    heading.setFont(
        new Font("Arial", Font.BOLD, 17)
    );

    String[] columns = {
        "Unit ID",
        "Vehicle Type",
        "Location",
        "Availability"
    };

    fleetTableModel = new DefaultTableModel(
        columns, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    JTable fleetTable = new JTable(fleetTableModel);

    fleetTable.setRowHeight(32);

    fleetTable.getTableHeader().setFont(
        new Font("Arial", Font.BOLD, 13)
    );

    JScrollPane scrollPane = new JScrollPane(
        fleetTable
    );

    fleetPanel.add(heading, BorderLayout.NORTH);
    fleetPanel.add(scrollPane, BorderLayout.CENTER);

    return fleetPanel;
}

private void refreshFleetTable() {

    fleetTableModel.setRowCount(0);

    ArrayList<EmergencyUnit> units =
        dispatchManager.getUnits();

    for (EmergencyUnit unit : units) {

        String vehicleType = "Unknown";

        if (unit instanceof Ambulance) {
            vehicleType = "Ambulance";
        }
        else if (unit instanceof FireEngine) {
            vehicleType = "Fire Engine";
        }
        else if (unit instanceof PoliceUnit) {
            vehicleType = "Police Unit";
        }

        String availability =
            unit.isAvailable() ? "AVAILABLE" : "BUSY";

        Object[] row = {
            unit.getUnitId(),
            vehicleType,
            unit.getLocation(),
            availability
        };

        fleetTableModel.addRow(row);
    }
}

private JPanel createActivityPanel() {

    JPanel panel = new JPanel(new BorderLayout(10, 10));

    panel.setBackground(Color.WHITE);

    panel.setBorder(
        BorderFactory.createEmptyBorder(15, 15, 15, 15)
    );

    JLabel heading = new JLabel("Emergency Activity History");

    heading.setFont(
        new Font("Arial", Font.BOLD, 18)
    );

    activityListModel = new DefaultListModel<>();

    activityList = new JList<>(activityListModel);

    activityList.setFont(
        new Font("Arial", Font.PLAIN, 14)
    );

    activityList.setFixedCellHeight(35);

    JScrollPane scrollPane = new JScrollPane(activityList);

    panel.add(heading, BorderLayout.NORTH);
    panel.add(scrollPane, BorderLayout.CENTER);

    return panel;
}

private void logActivity(String message) {

    String time = java.time.LocalTime.now()
            .withNano(0)
            .toString();

    String entry = "[" + time + "] " + message;

    activityListModel.addElement(entry);

    // Automatically scroll to the latest activity
    int lastIndex = activityListModel.size() - 1;

    activityList.ensureIndexIsVisible(lastIndex);
}

private void dispatchPendingAndLog() {

    // Capture all incidents waiting before dispatch
    ArrayList<Incident> pendingBefore =
        new ArrayList<>();

    for (Incident incident : incidentManager.getIncidents()) {

        if (incident.getStatus().equals("PENDING")) {
            pendingBefore.add(incident);
        }
    }

    // Process pending incidents
    incidentManager.dispatchPendingIncidents(
        dispatchManager
    );

    // Log every incident successfully dispatched
    for (Incident incident : pendingBefore) {

        if (incident.getStatus().equals("DISPATCHED")) {

            logActivity(
                "Incident #" + incident.getIncidentId()
                + " dispatched to "
                + incident.getAssignedUnit().getUnitId()
            );
        }
    }
}


}
