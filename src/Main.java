import java.util.Scanner;

public class Main {

    public record BodyData(double height, double weight) {}

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter your height in meters and weight in kilograms (e.g. 1.7 70).");
            String[] values = scanner.nextLine().split(" ");
            BodyData data = getValidInput(values);
            double bmi = calculateBMI(data.height, data.weight);
            System.out.println(defineBMI(bmi) + " (" + bmi + ").");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static BodyData getValidInput(String[] values) {
        if (values.length != 2) {
            throw new IllegalArgumentException("Your input is not valid. You should type two numbers separated by a single space.");
        }
        try {
            double height = Double.parseDouble(values[0].replace(",", "."));
            double weight = Double.parseDouble(values[1].replace(",", "."));
            if (height <= 0 || weight <= 0) {
                throw new IllegalArgumentException("It is impossible. Input values must be positive.");
            }
            return new BodyData(height, weight);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Your input is not valid. You should type numbers with no other characters.");
        }
    }

    private static double calculateBMI(double height, double weight) {
        return Math.round(weight / (height * height) * 10.0) / 10.0;
    }

    private static String defineBMI(double bmi) {
        if (bmi < 18.5) {
            return "Your BMI is below normal";
        } else if (bmi <= 25) {
            return "Your BMI is normal";
        } else {
            return "Your BMI is above normal";
        }
    }

}
