import java.util.Scanner;
public class problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hour: ");
        int h = sc.nextInt();

        System.out.print("Enter Minute: ");
        int m = sc.nextInt();

        double hourAngle = (h % 12) * 30+ (m * 0.5);
        double minuteAngle = m * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }
        System.out.println("Smaller Angle: " + angle);
        sc.close();
    }
}