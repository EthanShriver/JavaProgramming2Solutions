public class Incident {

    //private fields
    private String reporter;
    private IncidentType type;
    private Severity severity;
    private String description;

    //no arg constructor
    public Incident() {
        this("Unknown", IncidentType.OTHER, Severity.LOW, "N/A");
    }

    //full argument constructor
    public Incident(String reporter, IncidentType type, Severity severity, String description) {
        setReporter(reporter);
        setType(type);
        setSeverity(severity);
        setDescription(description);
    }

    //getters and setters

    //returns reporter
    public String getReporter() {
        return this.reporter;
    }

    //sets normalized reporter, handles null
    public void setReporter(String reporter) {
        if (reporter == null || reporter.trim().isEmpty()) {
            this.reporter = "Unknown";
        } else {
            this.reporter = reporter.trim();
        }
    }

    //returns incident type
    public IncidentType getType() {
        return this.type;
    }

    //sets incident type and handles null
    public void setType(IncidentType type) {
        if (type == null) {
            this.type = IncidentType.OTHER;
        } else {
            this.type = type;
        }
    }

    //returns severity
    public Severity getSeverity() {
        return this.severity;
    }

    //sets severity and handles null
    public void setSeverity(Severity severity) {
        if (severity == null) {
            this.severity = Severity.LOW;
        } else {
            this.severity = severity;
        }
    }

    //returns description
    public String getDescription() {
        return this.description;
    }

    //sets description and normalizes and handles null
    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            this.description = "N/A";
        } else {
            this.description = description.trim();
        }
    }

    //utilizes override to create a custom string description of the object called with this method
    @Override
    public String toString() {
        return "Reporter: " + this.reporter + " | Type: " + this.type + " | Severity: " + this.severity + "\n   Description: " + this.description;
    }

    //checks equality of two incidents and returns boolean results
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Incident other = (Incident) obj;

        boolean reporterMatch = this.reporter.trim().equalsIgnoreCase(other.reporter.trim());
        boolean typeMatch = this.type == other.type;
        boolean descMatch = this.description.trim().equalsIgnoreCase(other.description.trim());

        return reporterMatch && typeMatch && descMatch;
    }

}
