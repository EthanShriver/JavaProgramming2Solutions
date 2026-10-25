/**
 * NumberListAnalyzerApp is a GUI-based application that prompts the user for a mixed text string of numbers and junk, parses valid tokens into Doubles,
 * and displays a summary of statistics using NumberStats. Tokenizing Choice: Option 1 ([;\s]+) is used. We split on semicolons and whitespace
 * only, and let cleanToken strip all commas afterward.
 */
//imports
import javax.swing.JOptionPane;
import java.util.ArrayList;


public class NumberListAnalyzerApp {

    public static void main(String[] args){

    //step 1. prompt the user for input
        String inputLine = prompt("Enter a line of mixed numbers and text: ");

        //user cancels or submits nada
        if (inputLine == null || inputLine.trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "No input provided. Exiting application.");
            return;
        }

    //step 2. tokenize the line using simple pattern

        String[] tokens = tokenize(inputLine);

        ArrayList<Double> validValues = new ArrayList<>();
        ArrayList<String> invalidTokens = new ArrayList<>();
        NumberStats stats = new NumberStats();

    //step 3. process each token
        for (String token : tokens){
            String cleaned = cleanToken(token);

            //ignore empty tokens
            if (cleaned.isEmpty()){
                continue;
            }

            Double parsedValue = tryParseDouble(cleaned);
            if (parsedValue != null){
                validValues.add(parsedValue);
                stats.add(parsedValue);
            } else {
                //records invalid token
                invalidTokens.add(token);
            }
        }

    //step 4. build summary message
        String summary = buildSummary(validValues, invalidTokens, stats);

    //step 5. show final result dialogue
        JOptionPane.showMessageDialog(null, summary);
    }

    //helper methods

    //single input prompt
    public static String prompt(String message){
        return JOptionPane.showInputDialog(null, message);
    };

    //splits the line into tokens
    public static String[] tokenize(String line){
        if (line == null) return new String[0];
        return line.split("[;\\s]+");

    };

    //cleans a token by trimming and removing currency symbols and commas. preserves leading signs +/- and decimal points
    public static String cleanToken(String token){
        if (token == null) return "";
        return token.trim().replace("$","").replace(",","");

    };

    //attempts to parse a cleaned token into a double object. returns null if parsing fails
    public static Double tryParseDouble(String token){
        try {
            return Double.valueOf(token);
        } catch (NumberFormatException e){
            return null;
        }
    }

    //builds the multi-line output string
    public static String buildSummary(ArrayList<Double> values, ArrayList<String> invalids, NumberStats stats){
        StringBuilder sb = new StringBuilder();
        sb.append("Number List Analyzer - Summary\n");
        sb.append("------------------------------\n");

        //valid values count and list
        sb.append(String.format("Valid values (%d):   ", values.size()));
        if (values.isEmpty()){
            sb.append("(none)");
        } else {
            for (int i = 0; i < values.size(); i++) {
                sb.append(values.get(i));
                if (i < values.size() - 1) sb.append(", ");
            }
        }
        sb.append("\n");

        //invalid tokens count and list
        sb.append(String.format("Invalid tokens (%d): ", invalids.size()));
        if (invalids.isEmpty()){
            sb.append("(none)");
        } else {
            for (int i = 0; i < invalids.size(); i++) {
                sb.append(invalids.get(i));
                if (i < invalids.size() - 1) sb.append(", ");
            }
        }
        sb.append("\n\n");

        //append stats summary
        sb.append(stats.toString());

        return sb.toString();

    }
}
