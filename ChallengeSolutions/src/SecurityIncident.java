//imports
import javax.swing.JOptionPane;


//non-public object template class
class SecurityIncident {

    //attributes
    private String id;
    private String reporter;
    private String category;
    private int severity;
    private String description;

    // constructors

    // parameter const 4
    public SecurityIncident(String reporter, String category, int severity, String description) {

        this.reporter = reporter;
        this.category = category;
        this.severity = severity;
        this.description = description;

    }

    // parameter const 4
    public SecurityIncident() {

        this.reporter = " ";
        this.category = " ";
        this.severity = 0;
        this.description = " ";

    }

    //methods

    //this method escalates the severity of the specific security incident by 1 as long as it's not already at 5
    public void escalate() {

        if (this.severity < 5) {
           this.severity = this.severity + 1;
        }

    }

    //this method summarizes and returns a string containing the attributes paired to the object it's called for
    public String summary() {

        return "Incident Summary\n"
                + "Reporter: " + reporter + "\n"
                + "Category: " + category + "\n"
                + "Severity: " + severity + "\n"
                + "Description: " +"\n" + description;

    }
}
