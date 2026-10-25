/**this class prompts the user for passwords and if they are on the banned list the user will be prompted
again 3 times until either an acceptable password is entered or they are locked out **/

// imports to use methods in the code
import javax.swing.JOptionPane;
import java.nio.file.*;
import java.io.IOException;
import java.util.*;
import java.io.*;
public class BannedPasswordGate {

    public static void main(String[] args) {

    //creates a path to banned-passwords.txt
    Path bannedFile = Paths.get("banned-passwords.txt");

    //starts a try block to help catch errors
        try {

        // reads the lines from banned-passwords.txt and turns it into a list
        List<String> bannedPasswords = Files.readAllLines(bannedFile);

        //main for loop to iterate through password attempts
            for(int attempt = 1; attempt <= 3; attempt++) {

            //displays input dialog for the user to enter a password
            String password = JOptionPane.showInputDialog(null, "Enter a password (Attempt " + attempt
            + " of 3):");


            //checks if users input password matches any in banned list and if so banned becomes true
            boolean banned = bannedPasswords.contains(password);

            //checks if banned is true or false
            if (banned) {

                //tells the user this password is banned
                JOptionPane.showMessageDialog(null, "Password is banned");

                //opens audit-log.txt and appends to it
                PrintWriter outputFile = new PrintWriter(new FileWriter("audit-log.txt", true));

                //writes the attempt to audit-log.txt
                outputFile.println("Attempt " + attempt + ": " + password + " - BANNED");

                //closes the file
                outputFile.close();

                //displays a lockout message after entering 3 banned passwords
                if(attempt == 3) {
                    JOptionPane.showMessageDialog(null, "Access Denied - Too Many Invalid Attempts");
                }
            } else if (password == null || password.isEmpty()) {

                //tells user no password was entered
                JOptionPane.showMessageDialog(null, "No password entered");

                //opens audit-log.txt and appends to it
                PrintWriter outputFile = new PrintWriter(new FileWriter("audit-log.txt", true));

                //writes the attempt to audit-log.txt
                outputFile.println("Attempt " + attempt + ": NO ENTRY");

                //closes the file
                outputFile.close();

                //displays a lockout message after entering 3 banned passwords
                if(attempt == 3) {
                    JOptionPane.showMessageDialog(null, "Access Denied - Too Many Invalid Attempts");
                }

            } else {

                //tells the user this password is accepted
                JOptionPane.showMessageDialog(null, "Password Accepted");

                //opens audit-log.txt and appends to it
                PrintWriter outputFile = new PrintWriter(new FileWriter("audit-log.txt", true));

                //writes the attempt to audit-log.txt
                outputFile.println("Attempt " + attempt + ": " + password + " - ACCEPTED");

                //closes the file
                outputFile.close();

                //leaves loop because password entered was acceptable
                break;


            }
        }

    //catches any errors in reading banned-passwords.txt or writing to audit-log.txt
    } catch (IOException e) {

        //displays an error message instead of crashing the code
        JOptionPane.showMessageDialog(null, "Error reading/writing a file");
    }

    }
}
