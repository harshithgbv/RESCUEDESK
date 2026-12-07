
package rescuedesk.utils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;

import rescuedesk.models.*;
import rescuedesk.services.DispatchManager;
import rescuedesk.services.IncidentManager;

public class FileManager {

    private static final String FILE_PATH =
            "data/incidents.csv";

    // Escape CSV fields correctly
    private String escape(String value) {

        if (value == null) {
            value = "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    // Split a CSV row while respecting quoted commas
    private String[] parseCSV(String line) {

        ArrayList<String> fields = new ArrayList<>();

        StringBuilder field = new StringBuilder();

        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char ch = line.charAt(i);

            if (ch == '"') {

                if (insideQuotes &&
                    i + 1 < line.length() &&
                    line.charAt(i + 1) == '"') {

                    field.append('"');
                    i++;

                } else {
                    insideQuotes = !insideQuotes;
                }

            } else if (ch == ',' && !insideQuotes) {

                fields.add(field.toString());
                field.setLength(0);

            } else {
                field.append(ch);
            }
        }

        fields.add(field.toString());

        return fields.toArray(new String[0]);
    }

    // Save all incidents
    public void saveIncidents(ArrayList<Incident> incidents) {

        try {

            Path path = Paths.get(FILE_PATH);

            Files.createDirectories(path.getParent());

            try (BufferedWriter writer = Files.newBufferedWriter(
                    path, StandardCharsets.UTF_8)) {

                writer.write(
                    "ID,Description,Type,Severity,Status,"
                    + "AssignedUnit,ResolvedUnit"
                );

                writer.newLine();

                for (Incident incident : incidents) {

                    String assignedUnit = "";
                    String resolvedUnit = "";

                    if (incident.getAssignedUnit() != null) {
                        assignedUnit =
                            incident.getAssignedUnit().getUnitId();
                    }

                    if (incident.getResolvedUnitId() != null) {
                        resolvedUnit =
                            incident.getResolvedUnitId();
                    }

                    String row =
                        incident.getIncidentId() + ","
                        + escape(incident.getDescription()) + ","
                        + escape(incident.getType()) + ","
                        + escape(incident.getSeverity()) + ","
                        + escape(incident.getStatus()) + ","
                        + escape(assignedUnit) + ","
                        + escape(resolvedUnit);

                    writer.write(row);
                    writer.newLine();
                }
            }

            System.out.println("Incident data saved successfully.");

        } catch (IOException e) {

            System.err.println(
                "Error saving incident data: " + e.getMessage()
            );
        }
    }

    // Load incidents and reconnect assigned units
    public void loadIncidents(
            IncidentManager incidentManager,
            DispatchManager dispatchManager) {

        Path path = Paths.get(FILE_PATH);

        if (!Files.exists(path)) {
            System.out.println("No previous incident data found.");
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String line;

            // Skip CSV header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = parseCSV(line);

                if (data.length != 7) {
                    System.err.println(
                        "Skipping invalid CSV record: " + line
                    );
                    continue;
                }

                int id = Integer.parseInt(data[0]);

                String description = data[1];
                String type = data[2];
                String severity = data[3];
                String status = data[4];
                String assignedUnitId = data[5];
                String resolvedUnitId = data[6];

                EmergencyUnit assignedUnit = null;

                // Reconnect dispatched incident to its unit
                if ("DISPATCHED".equalsIgnoreCase(status)) {

                    for (EmergencyUnit unit :
                            dispatchManager.getUnits()) {

                        if (unit.getUnitId().equals(assignedUnitId)) {

                            assignedUnit = unit;
                            unit.setAvailable(false);
                            break;
                        }
                    }

                    // Avoid a dispatched incident without a unit
                    if (assignedUnit == null) {

                        System.err.println(
                            "Unit not found for incident #" + id
                            + ". Restoring it as PENDING."
                        );

                        status = "PENDING";
                    }
                }

                Incident incident = new Incident(
                    id,
                    description,
                    type,
                    severity,
                    status,
                    resolvedUnitId.isEmpty()
                        ? null : resolvedUnitId,
                    assignedUnit
                );

                incidentManager.addLoadedIncident(incident);
            }

            System.out.println("Incident data loaded successfully.");

        } catch (IOException | NumberFormatException e) {

            System.err.println(
                "Error loading incident data: " + e.getMessage()
            );
        }
    }
}
