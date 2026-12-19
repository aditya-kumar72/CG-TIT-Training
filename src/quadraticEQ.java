import java.util.Scanner;
public class quadraticEQ {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a: ");
            double a = sc.nextDouble();
            System.out.print("Enter b: ");
            double b = sc.nextDouble();
            System.out.print("Enter c: ");
            double c = sc.nextDouble();

            if (a == 0) {
                System.out.println("Not a quadratic equation");
            } else {
                double d = b * b - 4 * a * c;

                System.out.printf("Discriminant: ", d);

                if (d > 0) {
                    double r1 = (-b + Math.sqrt(d)) / (2 * a);
                    double r2 = (-b - Math.sqrt(d)) / (2 * a);

                    System.out.println(" | Nature: Two Real Roots");
                    System.out.printf("Root 1:  | Root 2: ", r1, r2);
                } else if (d == 0) {
                    double r = -b / (2 * a);

                    System.out.println(" | Nature: One Repeated Real Root");
                    System.out.printf("Root: ", r);
                } else {
                    System.out.println(" | Nature: Complex (No Real Roots)");
                }
            }
        }
    }
