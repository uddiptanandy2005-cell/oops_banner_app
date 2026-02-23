import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheitResult = (celsius * 9/5) + 32;

        System.out.println("The " + celsius + " celsius is " 
        + fahrenheitResult + " fahrenheit");
    }
}



import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        double celsiusResult = (fahrenheit - 32) * 5/9;

        System.out.println("The " + fahrenheit + " fahrenheit is " 
        + celsiusResult + " celsius");
    }
}



import java.util.Scanner;

public class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter bonus: ");
        double bonus = input.nextDouble();

        double income = salary + bonus;

        System.out.println("The salary is INR " + salary + 
        " and bonus is INR " + bonus + 
        ". Hence Total Income is INR " + income);
    }
}




import java.util.Scanner;

public class TravelDetails {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = input.next();

        System.out.print("Enter from city: ");
        String fromCity = input.next();

        System.out.print("Enter via city: ");
        String viaCity = input.next();

        System.out.print("Enter to city: ");
        String toCity = input.next();

        System.out.print("Enter distance from to via (km): ");
        double fromToVia = input.nextDouble();

        System.out.print("Enter distance via to final (km): ");
        double viaToFinalCity = input.nextDouble();

        System.out.print("Enter time from to via (minutes): ");
        double timeFromToVia = input.nextDouble();

        System.out.print("Enter time via to final (minutes): ");
        double timeViaToFinalCity = input.nextDouble();

        double totalDistance = fromToVia + viaToFinalCity;
        double totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + 
        " from " + fromCity + " to " + toCity + 
        " via " + viaCity + " is " + totalDistance + 
        " km and the Total Time taken is " + totalTime + " minutes");
    }
}



import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        int temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println("The swapped numbers are " 
        + number1 + " and " + number2);
    }
}



import java.util.Scanner;

public class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side1 (meters): ");
        double side1 = input.nextDouble();

        System.out.print("Enter side2 (meters): ");
        double side2 = input.nextDouble();

        System.out.print("Enter side3 (meters): ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double rounds = 5000 / perimeter;

        System.out.println("The total number of rounds the athlete will run is " 
        + rounds + " to complete 5 km");
    }
}





import java.util.Scanner;

public class DivideChocolates {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int chocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        int children = input.nextInt();

        int each = chocolates / children;
        int remaining = chocolates % children;

        System.out.println("The number of chocolates each child gets is " 
        + each + " and the number of remaining chocolates are " + remaining);
    }
}




import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter Rate: ");
        double rate = input.nextDouble();

        System.out.print("Enter Time: ");
        double time = input.nextDouble();

        double si = principal * rate * time / 100;

        System.out.println("The Simple Interest is " + si +
        " for Principal " + principal +
        ", Rate of Interest " + rate +
        " and Time " + time);
    }
}




import java.util.Scanner;

public class PoundsToKg {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double pounds = input.nextDouble();

        double kg = pounds / 2.2;

        System.out.println("The weight of the person in pounds is " 
        + pounds + " and in kg is " + kg);
    }
}




import java.util.Scanner;

public class Handshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();

        int handshakes = (n * (n - 1)) / 2;

        System.out.println("The maximum number of possible handshakes is " 
        + handshakes);
    }
}





import java.util.Scanner;

public class WeightConvert {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();

        double kg = weight / 2.2;

        System.out.println("The weight of the person in pound is " 
        + weight + " and in kg is " + kg);
    }
}