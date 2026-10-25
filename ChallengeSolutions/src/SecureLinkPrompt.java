import javax.swing.JOptionPane;

public class SecureLinkPrompt {

    public static void main(String[] args) {

        // welcome popup
        JOptionPane.showMessageDialog(null, "Welcome to the Secure Link Checker");

        // grabs url from user
        String url = JOptionPane.showInputDialog("Enter a website URL: ");

        /** decision structure will first check if the URL is not secure with http, then secure with https, then
        unknown if the URL contains neither of those options then provide the corresponding popup **/

        if (url.startsWith("http://")) {

            JOptionPane.showMessageDialog(null, "Your URL is not secure");

        } else if (url.startsWith("https://")){

            JOptionPane.showMessageDialog(null, "Your URL is secure");

        } else {

            JOptionPane.showMessageDialog(null, "This protocol is unknown, Sorry");

        }



    }





}
