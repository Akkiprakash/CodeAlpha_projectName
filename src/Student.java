import java.util.ArrayList;
import java.util.Scanner;

public class Student {

    public static void main(String[] args) {
        ArrayList<Double> grades = new ArrayList<>();
        Scanner input = new Scanner(System.in);

        System.out.println("Enter student grades (type -1 to finish):");
        double grade;
        while (true) {
            grade = input.nextDouble();
            if (grade == -1) break;
            grades.add(grade);
        }

        if (grades.size() == 0) {
            System.out.println("No grades were entered.");
        } else {
            System.out.println("Summary Report:");
            System.out.println("Average grade: " + calculateAverage(grades));
            System.out.println("Highest grade: " + findHighest(grades));
            System.out.println("Lowest grade : " + findLowest(grades));
            System.out.println("All grades: " + grades);
        }
    }

    public static double calculateAverage(ArrayList<Double> grades) {
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.size();
    }

    public static double findHighest(ArrayList<Double> grades) {
        double max = grades.get(0);
        for (double g : grades)
            if (g > max) max = g;
        return max;
    }

    public static double findLowest(ArrayList<Double> grades) {
        double min = grades.get(0);
        for (double g : grades)
            if (g < min) min = g;
        return min;
    }
}
