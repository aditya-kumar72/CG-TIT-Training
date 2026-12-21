import java.util.Scanner;
public class CombinedAccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        String view = (code % 2 == 1) ? "Yes" : "No";
        String edit = (code / 2 % 2 == 1) ? "Yes" : "No";
        String delete = (code / 4 % 2 == 1) ? "Yes" : "No";

        System.out.println("Code " + code + " -> View: " + view +
                " | Edit: " + edit + " | Delete: " + delete);
    }
}

