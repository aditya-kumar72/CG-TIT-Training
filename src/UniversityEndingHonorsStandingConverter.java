import java.util.Scanner;
public class UniversityEndingHonorsStandingConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three subject marks: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        int total = m1 + m2 + m3;

        double percentage = total / 3.0;
        double score = percentage / 10.0;

        boolean subjectFail = m1 < 40 || m2 < 40 || m3 < 40;

        boolean distinctionEligible =
                m1 >= 50 && m2 >= 50 && m3 >= 50;

        String standing = subjectFail ? "Fail" :
                (score >= 8.5 && distinctionEligible) ? "First Division with Distinction" :
                        score >= 6.0 ? "First Division" : score >= 4.0 ? "Pass" : "Fail";

        System.out.println("Percentage: " + percentage + "%");
        System.out.println("10-Point Score: " + score);
        System.out.println("Academic Standing: " + standing);
    }
}

