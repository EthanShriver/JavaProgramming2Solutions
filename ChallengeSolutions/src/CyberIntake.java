import javax.swing.*;

public class CyberIntake {

    public static void main(String[] args) {

        //This is my initial popup
        JOptionPane.showMessageDialog(null, "Welcome to the CyberNet Card");


        //These lines gather all my info from the user
        String FullName = JOptionPane.showInputDialog("Enter your full name: ");
        String Role = JOptionPane.showInputDialog("Enter your role/title: ");
        String Organization = JOptionPane.showInputDialog("Enter your org/school: ");

        //This rolls all the info into one big string
        String FinalPop = "-----ID SUMMARY-----\n" + "Name: " + FullName + "\n" + "Role: " + Role + "\n" +
                "Organization: " + Organization;

        //displays string
        JOptionPane.showMessageDialog(null, FinalPop);

        }


    }
