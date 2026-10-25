/**this class prompts the user for 5 test scores and determines the letter grade for each of them, the scores are also
 calculated into an average and displayed alongside and average letter grade**/


//imports
import javax.swing.JOptionPane;

public class AverageGrade {
    //main method
    public static void main(String[] args){

        //entry message

        JOptionPane.showMessageDialog(null, "Welcome to the Average Grade Calculator");

        //prompt the user for 5 scores

        double score1 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #1: "));

        //while loop to make sure the entered number is between 0 and 100
        while (score1 < 0 || score1 > 100) {
            JOptionPane.showMessageDialog(null,
                    "Invalid score. Enter a score from 0 to 100.");

            score1 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #1: "));
        }

        double score2 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #2: "));

        while (score2 < 0 || score2 > 100) {
            JOptionPane.showMessageDialog(null,
                    "Invalid score. Enter a score from 0 to 100.");

            score2 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #2: "));
        }

        double score3 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #3: "));

        while (score3 < 0 || score3 > 100) {
            JOptionPane.showMessageDialog(null,
                    "Invalid score. Enter a score from 0 to 100.");

            score3 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #3: "));
        }

        double score4 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #4: "));

        while (score4 < 0 || score4 > 100) {
            JOptionPane.showMessageDialog(null,
                    "Invalid score. Enter a score from 0 to 100.");

            score4 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #4: "));
        }

        double score5 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #5: "));

        while (score5 < 0 || score5 > 100) {
            JOptionPane.showMessageDialog(null,
                    "Invalid score. Enter a score from 0 to 100.");

            score5 = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Score #5: "));
        }
        //calling the letter grade method for each score given and storing it in a variable

        String grade1 = determineGrade(score1);
        String grade2 = determineGrade(score2);
        String grade3 = determineGrade(score3);
        String grade4 = determineGrade(score4);
        String grade5 = determineGrade(score5);

        //call the method responsible for calculating the average

        double average = calcAverage(score1, score2, score3, score4, score5);

        //determines letter grade for average

        String averageGrade = determineGrade(average);

        //final message popup

        JOptionPane.showMessageDialog(null,"Test Average and Grade - Results" + "\n ---------------------------"
        + "\nScore 1: " + score1 + "   -   " + grade1 + "\nScore 2: " + score2 + "   -   " + grade2 + "\nScore 3: " + score3 + "   -   " + grade3
        + "\nScore 4: " + score4 + "   -   " + grade4 + "\nScore 5: " + score5 + "   -   " + grade5 + "\n" + String.format("Average: %.2f", average)
        + "\n" + "Grade: " + averageGrade);
    }

    //method used to determine the letter grade of a given score

    public static String determineGrade(double score) {
        
        if (score >= 90){

            return "A";

        } else if (score >= 80) {

            return "B";

        } else if (score >= 70) {

            return "C";

        } else if (score >= 60) {

            return "D";
        } else {

            return "F";
        }

    }

    //method used to calculate the average score

    public static double calcAverage(double s1, double s2, double s3, double s4, double s5) {

       double average = (s1 + s2 + s3 + s4 + s5) / 5;

       return average;
    }
}
