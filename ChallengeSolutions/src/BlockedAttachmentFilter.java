/** This program prompts the user for banned extensions to add to a default array list, then also prompt the user for
 3 filenames to check if their extensions are contained within the banned extensions array. All of this information is
 then presented in a neat final popup message displaying the extensions, files checked and the result, and how many
 were blocked out of the 3. **/

//imports

import javax.swing.JOptionPane;
import java.util.ArrayList;


//public class
public class BlockedAttachmentFilter {

    public static void main(String[] args){

        //opening message
        JOptionPane.showMessageDialog(null, "Welcome to the Blocked Attachment Filter System");

        //default array
        String[] extensionsArray = {"exe","bat","js","vbs","scr","ps1"};

        //empty arraylist
        ArrayList<String> blocked = new ArrayList<>();

        //copy default array into object
        for (int i = 0; i < extensionsArray.length; i++) {
            blocked.add(extensionsArray[i]);
        }


        //prompt user to input 3 new blocked extensions
        for (int i = 1; i <= 3; i++) {

            String input = JOptionPane.showInputDialog("Enter blocked extension #" + i + "\nPress Cancel or leave blank to stop.");

            //breaks loop if null is entered
            if (input == null) {
                break;
            }

            //normalizing
            input = input.trim().toLowerCase();

            //breaks loop if user pressed cancel
            if (input.isEmpty()) {
                break;
            }

            //normalizing
            if (input.startsWith(".")) {
                input = input.substring(1);
            }

            //add to array object
            blocked.add(input);
        }

        //start final summary
        String summary = "Blocked Attachment Filter - Summary\n";
        summary += "-----------------------------------\n";
        summary += "Final blocked extensions: ";

        //add newly acquired blocked extensions to the summary
        for (int i = 0; i < blocked.size(); i++) {

            summary += blocked.get(i);

            //adds commas except for last extension
            if (i < blocked.size() - 1) {
                summary += ", ";
            }
        }

        summary += "\n\nFiles checked:\n";

        //keeps track of # of blocked files
        int blockedCount = 0;

        //prompt user for 3 filenames
        for (int i = 1; i <= 3; i++) {

            String filename = JOptionPane.showInputDialog(
                    "Enter filename #" + i
            );

            //locate .
            int dotPosition = filename.lastIndexOf(".");

            String ext;

            //if dot found then remove it and filename
            if (dotPosition != -1) {
                ext = filename.substring(dotPosition + 1);
            } else {
                // no dot means no ext
                ext = "";
            }

            //normalizing
            ext = ext.toLowerCase();

            //blocked decision structure
            if (blocked.contains(ext)) {

                summary += i + ") \"" + filename + "\" -> BLOCKED\n";

                //increases # of blocked files
                blockedCount++;

            } else {

                summary += i + ") \"" + filename + "\" -> OK\n";
            }
        }

        //final block count
        summary += "\nBlocked: " + blockedCount + " of 3";


        //final message dialog
        JOptionPane.showMessageDialog(null, summary);

    }
}
