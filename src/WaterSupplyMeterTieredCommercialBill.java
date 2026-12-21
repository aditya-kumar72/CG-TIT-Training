import java.util.Scanner;
public class WaterSupplyMeterTieredCommercialBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Water Usage in kL: ");
        double usage = sc.nextDouble();

        double charge = usage <= 20 ? usage * 15 : usage <= 50 ? 20 * 15 + (usage - 20) * 28 :
                        20 * 15 + 30 * 28 + (usage - 50) * 42;

        double rebate = usage < 15 ? 100 : 0;

        double levy = usage > 60 ? charge * 0.12 : 0;

        double total = charge - rebate + levy;

        System.out.println("Usage Charge: Rs " + charge);
        System.out.println("Rebate: Rs " + rebate);
        System.out.println("Levy (12%): Rs " + levy);
        System.out.println("Total: Rs " + total);
    }
}

