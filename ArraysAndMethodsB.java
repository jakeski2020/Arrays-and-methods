   //worked with chloe for this part
   import java.util.Arrays;
public class ArraysAndMethodsB {
      public static void main(String[] args) {
        double avg1 = average(10, 8, 9);
        System.out.println("Average of (10, 8, 9): " + avg1);
        double[] scores = {100, 90, 80, 100, 80};
        double avg2 = average(scores);
        System.out.println("Average of scores array: " + avg2);
    }
    public static double average(double ... values) {
        if (values.length == 0) {
            return 0;
        }
        double sum = 0;
        for (double value : values) {
            sum += value;
        }
        return sum / values.length;
    }
}
