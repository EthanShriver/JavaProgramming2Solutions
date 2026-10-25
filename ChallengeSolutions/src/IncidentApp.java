/**this program is used to build security incidents reports by using another class to
 have a template to build the object from, accepts info from the user about the security incident
**/
//imports
import javax.swing.JOptionPane;

//driver class
public class IncidentApp {

    //main method
    public static void main(String[] args){

    //prompt user for the attributes of a security incident

        String reporter = JOptionPane.showInputDialog(null, "Who is reporting this incident?: ");
        String category = JOptionPane.showInputDialog(null, "What category does this incident fall under?: ");
        String severity = JOptionPane.showInputDialog(null, "On a 1-5 scale how severe is this incident?: ");
        int severityNum = Integer.parseInt(severity);

        //doesn't accept numbers other than 1-5
        while (severityNum <= 0 || severityNum > 5) {
            JOptionPane.showMessageDialog(null,
                    "Invalid number. Enter a # from 1 to 5.");

            severityNum = Integer.parseInt(JOptionPane.showInputDialog(null, "On a 1-5 scale how severe is this incident?: "));
        }

        String description = JOptionPane.showInputDialog(null, "Provide a short description of the incident: ");

        //initializes new object securityIncident1
        SecurityIncident securityIncident1 = new SecurityIncident(reporter, category, severityNum, description);
        //escalates the severity of the object by 1
        securityIncident1.escalate();
        //provides a GUI summary of the prompted info
        JOptionPane.showMessageDialog(null,securityIncident1.summary());
    }


}
