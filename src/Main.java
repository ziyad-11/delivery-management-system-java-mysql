
import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, m;
        System.out.println("=== Delivery Management System ===");
        System.out.print("Number of customers: ");
        n = sc.nextInt();
        System.out.print("Number of drivers: ");
        m = sc.nextInt();

        if (n <= 0 || m <= 0) {
            System.out.println("Customers and drivers must be positive.");
            return;
        }

        int[] order = new int[n], travel = new int[n];
        int[] available = new int[m], workload = new int[m];
        int[] assigned = new int[n], completion = new int[n];
        Arrays.fill(assigned, -1);

        System.out.println("Enter order time and travel time:");
        for (int i = 0; i < n; i++) {
            order[i] = sc.nextInt();
            travel[i] = sc.nextInt();

            if (order[i] < 0 || travel[i] <= 0 ||
                (i > 0 && order[i] < order[i - 1])) {
                System.out.println("Invalid input: use chronological order and positive travel times.");
                return;
            }
        }

        int success = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (available[j] <= order[i]) {
                    assigned[i] = j;
                    completion[i] = order[i] + travel[i];
                    available[j] = completion[i];
                    workload[j]++;
                    success++;
                    break;
                }
            }
        }

        System.out.println("\n--- Delivery Assignments ---");
        for (int i = 0; i < n; i++) {
            if (assigned[i] == -1)
                System.out.println("C" + (i + 1) + " - No Food :-(");
            else
                System.out.println("C" + (i + 1) + " - D" +
                    (assigned[i] + 1) + " | Completes at " + completion[i]);
        }

        System.out.println("\n--- Driver Workload ---");
        for (int j = 0; j < m; j++)
            System.out.println("D" + (j + 1) + ": " + workload[j] + " deliveries");

        int rejected = n - success;
        System.out.println("\n--- Capacity & Rejection Insights ---");
        System.out.println("Total orders: " + n);
        System.out.println("Assigned orders: " + success);
        System.out.println("Rejected orders: " + rejected);
        System.out.printf("Success rate: %.1f%%%n", success * 100.0 / n);
        System.out.printf("Rejection rate: %.1f%%%n", rejected * 100.0 / n);
        System.out.println(rejected > 0
            ? "Suggestion: Review driver availability and delivery capacity."
            : "Status: All orders were assigned successfully.");

        String url = "jdbc:mysql://localhost:3306/delivery_db";
        System.out.print("\nEnter MySQL root password: ");
        String password = sc.next();

        String sql = "INSERT INTO deliveries " +
            "(customer_id, order_time, travel_time, driver_id, completion_time, status) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, "root", password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            try (Statement clear = con.createStatement()) {
                clear.executeUpdate("DELETE FROM deliveries");
            }

            for (int i = 0; i < n; i++) {
                ps.setInt(1, i + 1);
                ps.setInt(2, order[i]);
                ps.setInt(3, travel[i]);

                if (assigned[i] == -1) {
                    ps.setNull(4, Types.INTEGER);
                    ps.setNull(5, Types.INTEGER);
                    ps.setString(6, "REJECTED");
                } else {
                    ps.setInt(4, assigned[i] + 1);
                    ps.setInt(5, completion[i]);
                    ps.setString(6, "ASSIGNED");
                }
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("Database saved successfully: " + n + " orders.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

        sc.close();
    }
}
