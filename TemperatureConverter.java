import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input temperature value
        System.out.print("Enter temperature value: ");
        double temperature = sc.nextDouble();

        // Input original unit
        System.out.print("Enter unit (C for Celsius, F for Fahrenheit, K for Kelvin): ");
        char unit = sc.next().toUpperCase().charAt(0);

        double celsius, fahrenheit, kelvin;

        switch (unit) {
            case 'C':
                celsius = temperature;
                fahrenheit = (celsius * 9 / 5) + 32;
                kelvin = celsius + 273.15;
                break;

            case 'F':
                fahrenheit = temperature;
                celsius = (fahrenheit - 32) * 5 / 9;
                kelvin = celsius + 273.15;
                break;

            case 'K':
                kelvin = temperature;
                celsius = kelvin - 273.15;
                fahrenheit = (celsius * 9 / 5) + 32;
                break;

            default:
                System.out.println("Invalid unit entered!");
                sc.close();
                return;
        }

        // Display results
        System.out.println("\nConverted Temperatures:");
        System.out.printf("Celsius: %.2f °C%n", celsius);
        System.out.printf("Fahrenheit: %.2f °F%n", fahrenheit);
        System.out.printf("Kelvin: %.2f K%n", kelvin);

        sc.close();
    }
}
