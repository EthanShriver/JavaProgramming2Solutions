/**


    This program will let us determine if a date is magical, based on the sum of the month and day. If they equal
    the 2-digit year, then if it is a magic date.


**/

import javax.swing.JOptionPane;


public class MagicDate {

    public static void main(String[] args) {

        int year = Integer.parseInt(JOptionPane.showInputDialog("Enter year: "));
        int month = Integer.parseInt(JOptionPane.showInputDialog("Enter month: "));
        int day = Integer.parseInt(JOptionPane.showInputDialog("Enter day: "));

        int result = month + day;

        if(result == year){

            JOptionPane.showMessageDialog(null, "Your DOB is a magic date.");

        } else {

            JOptionPane.showMessageDialog(null, "Your DOB is a magic date.");

        }

    }

}
