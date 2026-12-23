import java.util.Scanner;
public class TimeArrivalProblem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Departure Hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter Departure Minute: ");
        int minute = sc.nextInt();

        System.out.print("Enter Travel Duration: ");
        int duration = sc.nextInt();

        int totalMinutes = (hour * 60) + minute + duration;

        int days = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        System.out.print("Arrival Time: ");

        if (arrivalHour < 10) {
            System.out.print("0");
        }
        System.out.print(arrivalHour + ":");

        if (arrivalMinute < 10) {
            System.out.print("0");
        }
        System.out.print(arrivalMinute);

        System.out.println(" (+" + days + " day)");
    }
}