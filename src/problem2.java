import java.util.Scanner;

public class problem2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().charAt(0);

        System.out.print("Enter Weight: ");
        double weight = sc.nextDouble();

        System.out.print("Is Hazardous? (Yes/No): ");
        String hazardous = sc.next();

        System.out.print("Is Priority? (Yes/No): ");
        String priority = sc.next();

        double rate = 0;
        if (zone == 'N') {
            rate = 12;
        } else if (zone == 'S') {
            rate = 15;
        } else if (zone == 'E') {
            rate = 18;
        } else if (zone == 'W') {
            rate = 14;
        } else {
            System.out.println("Invalid Zone");
            sc.close();
            return;
        }
        double baseCharge = weight * rate;
        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }
        double hazardFee = 0;
        if (hazardous.equalsIgnoreCase("Yes")) {
            hazardFee = 500;
        }
        double total = baseCharge + heavyFee + hazardFee;
        if (priority.equalsIgnoreCase("Yes")) {
            total = total * 1.25;
        }
        System.out.printf("Zone Base Charge  : ", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : ", heavyFee);
        System.out.printf("Hazard Escort Fee : ", hazardFee);
        System.out.printf("Priority Total    : ", total);


    }
}
