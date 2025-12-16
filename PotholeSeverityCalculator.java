import java.util.Scanner;

public class PotholeSeverityCalculator {

    public static void main(String[] args) {
6
        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("      ROAD POTHOLE SEVERITY CALCULATOR");
        System.out.println("======================================\n");

        // User input
        System.out.print("Enter pothole length (cm): ");
        double length = sc.nextDouble();

        System.out.print("Enter pothole width (cm): ");
        double width = sc.nextDouble();

        System.out.print("Enter pothole depth (cm): ");
        double depth = sc.nextDouble();
        sc.nextLine(); // consume newline

        System.out.print("Enter traffic volume (Low / Medium / High): ");
        String traffic = sc.nextLine().trim().toLowerCase();

        // Calculate area
        double area = length * width;

        // Determine severity
        String severity = "";
        String advice = "";

        if ((area > 1500) || (depth > 5) || traffic.equals("high")) {
            severity = "High";
            advice = "Immediate repair required!";
        } else if ((area >= 500 && area <= 1500) || (depth >= 2 && depth <= 5) || traffic.equals("medium")) {
            severity = "Medium";
            advice = "Repair recommended soon.";
        } else {
            severity = "Low";
            advice = "Minor pothole. Monitor regularly.";
        }

        // Generate Report ID
        int reportId = (int)(Math.random() * 90000) + 10000;

        // Display output
        System.out.println("\n---------------- POTHOLE REPORT ----------------");
        System.out.println("Report ID       : PH-" + reportId);
        System.out.println("Pothole Area    : " + area + " cm²");
        System.out.println("Depth           : " + depth + " cm");
        System.out.println("Traffic Volume  : " + traffic.substring(0,1).toUpperCase() + traffic.substring(1));
        System.out.println("Severity Level  : " + severity);
        System.out.println("Advice          : " + advice);
        System.out.println("------------------------------------------------");

        sc.close();
    }
}