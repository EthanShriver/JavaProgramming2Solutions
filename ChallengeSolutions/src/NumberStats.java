
//number stats class
public class NumberStats {

    //private fields

    private int count;
    private double sum;
    private double min;
    private double max;

    //constructor initializes stats for a new collection
    public NumberStats(){
        this.count = 0;
        this.sum = 0.0;
        this.min = Double.MAX_VALUE;
        this.max = -Double.MAX_VALUE;
    }

    //methods

    //adding method
    public void add(double value){
        if (count == 0){
            min = value;
            max = value;
        } else {
            if (value<min) min = value;
            if (value>max) max = value;
        }
        sum += value;
        count++;
    }

    //average method
    public double getAverage(){
        if (count == 0) return 0.0;
        return sum/count;

    }

    //multi-line summary method
    @Override
    public String toString(){
        if (count == 0){
            return "Sum:      0.0\nAverage:  0.0\nMin:      N/A\nMax:      N/A";

        }
        return String.format("Sum:      %.2f\nAverage:  %.2f\nMin:      %.2f\nMax:      %.2f", sum, getAverage(), min, max);

    }

}
