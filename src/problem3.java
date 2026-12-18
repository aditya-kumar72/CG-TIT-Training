import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter date (dd-MM-yyyy): ");
        String input = sc.nextLine();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate date = LocalDate.parse(input, format);
        LocalDate nextDate = date.plusDays(1);
        System.out.println("Next Date: " + nextDate.format(format));
        sc.close();
    }
}
