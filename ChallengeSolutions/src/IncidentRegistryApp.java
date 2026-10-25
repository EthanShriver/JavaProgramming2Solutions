/**
 This Java GUI application collects up to three security incidents from user-provided dialog inputs and stores them in a registry.
 It automatically filters out duplicate entries based on the reporter, type, and description, and then displays a final multi-line summary report.
 **/

//imports

    import javax.swing.JOptionPane;
    import java.util.ArrayList;

    //enums

    enum IncidentType { PHISHING, MALWARE, ACCESS, NETWORK, OTHER }
    enum Severity { LOW, MEDIUM, HIGH, CRITICAL }

public class IncidentRegistryApp {

    public static void main(String[] args) {

        //welcome popup
        JOptionPane.showMessageDialog(null,"Welcome to the Incident Registry App");
        //creates a new array list that stores references to incidents
        ArrayList<Incident> registry = new ArrayList<>();
        int duplicatesIgnored = 0;

        //loops 3 times to collect incidents and check for dupes
        for (int i = 0; i < 3; i++) {
            Incident newIncident = createIncidentFromDialogs();

            //checks for existing incident using overridden equals
            boolean isDuplicate = false;
            for (int j = 0; j < registry.size(); j++) {

                Incident existing = registry.get(j);

                if (existing.equals(newIncident)) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate) {
                duplicatesIgnored++;
            } else {
                registry.add(newIncident);
            }
        }

        //builds and displays summary
        String summary = buildSummary(registry, duplicatesIgnored);
        JOptionPane.showMessageDialog(null, summary);
    }

    //method used to prompt the user
    public static String prompt(String message) {
        return JOptionPane.showInputDialog(null, message);
    }

    //normalizes received incident types and sets default
    public static IncidentType parseType(String s) {
        if (s == null) {
            return IncidentType.OTHER;
        }
        String trimmed = s.trim().toUpperCase();
        switch (trimmed) {
            case "PHISHING":
                return IncidentType.PHISHING;
            case "MALWARE":
                return IncidentType.MALWARE;
            case "ACCESS":
                return IncidentType.ACCESS;
            case "NETWORK":
                return IncidentType.NETWORK;
            case "OTHER":
                return IncidentType.OTHER;
            default:
                return IncidentType.OTHER;
        }
    }

    //normalizes received severity and sets default
    public static Severity parseSeverity(String s) {
        if (s == null) {
            return Severity.LOW;
        }
        String trimmed = s.trim().toUpperCase();
        switch (trimmed) {
            case "LOW":
                return Severity.LOW;
            case "MEDIUM":
                return Severity.MEDIUM;
            case "HIGH":
                return Severity.HIGH;
            case "CRITICAL":
                return Severity.CRITICAL;
            default:
                return Severity.LOW;
        }
    }

    //prompts the user for information and creates and incident object
    public static Incident createIncidentFromDialogs() {
        String reporterInput = prompt("Enter Reporter Name:");
        String typeInput = prompt("Enter Incident Type (PHISHING, MALWARE, ACCESS, NETWORK, OTHER):");
        String severityInput = prompt("Enter Severity (LOW, MEDIUM, HIGH, CRITICAL):");
        String descInput = prompt("Enter Description:");

        IncidentType type = parseType(typeInput);
        Severity severity = parseSeverity(severityInput);

        return new Incident(reporterInput, type, severity, descInput);
    }

    //produces the final summary
    public static String buildSummary(ArrayList<Incident> registry, int duplicatesIgnored) {
        StringBuilder sb = new StringBuilder();
        sb.append("Incident Registry - Summary\n");
        sb.append("---------------------------\n");
        sb.append("Incidents stored:    ").append(registry.size()).append("\n");
        sb.append("Duplicates ignored:  ").append(duplicatesIgnored).append("\n\n");

        for (int i = 0; i < registry.size(); i++) {
            sb.append((i + 1)).append(") ").append(registry.get(i).toString()).append("\n");
        }

        return sb.toString();
    }
}
