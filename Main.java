import java.util.*;
import java.sql.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = null;
        PreparedStatement pst = null;

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bookmyshow",
                    "root",
                    "shyam@88hari"
            );

            System.out.println("Database Connected Successfully!\n");

        } catch (Exception e) {
            System.out.println("DB Connection Failed!");
            return;
        }

        System.out.print("Enter theatres: ");
        int t = sc.nextInt(); sc.nextLine();

        String[] theatre = new String[t];
        int[] showCount = new int[t];
        String[][] movie = new String[t][10], time = new String[t][10];
        double[][] price = new double[t][10];
        int[][] seats = new int[t][10];

        for (int i = 0; i < t; i++) {
            System.out.print("\nTheatre Name: ");
            theatre[i] = sc.nextLine();
            System.out.print("Shows: ");
            showCount[i] = sc.nextInt(); sc.nextLine();

            for (int j = 0; j < showCount[i]; j++) {
                System.out.print("\nMovie Name: ");
                movie[i][j] = sc.nextLine();
                System.out.print("Time: ");
                time[i][j] = sc.nextLine();
                System.out.print("Ticket Price: ");
                price[i][j] = sc.nextDouble();
                System.out.print("Seats: ");
                seats[i][j] = sc.nextInt(); sc.nextLine();
            }
        }

        int ch;

        do {
            System.out.println("\n--- BOOKMYSHOW ---");
            System.out.println("1. View Shows");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) {
                for (int i = 0; i < t; i++) {
                    System.out.println("\n" + theatre[i]);
                    for (int j = 0; j < showCount[i]; j++)
                        System.out.println("  " + (j + 1) + ") " + movie[i][j] + " | " + time[i][j] +
                                " | Rs." + price[i][j] + " | Seats:" + seats[i][j]);
                }
            }

            else if (ch == 2) {

                for (int i = 0; i < t; i++) System.out.println((i + 1) + ". " + theatre[i]);
                System.out.print("Theatre: ");
                int tid = sc.nextInt(); sc.nextLine(); tid--;

                for (int j = 0; j < showCount[tid]; j++)
                    System.out.println((j + 1) + ". " + movie[tid][j] + " | " + time[tid][j] +
                            " | Rs." + price[tid][j] + " | Seats:" + seats[tid][j]);

                System.out.print("Show: ");
                int sid = sc.nextInt(); sc.nextLine(); sid--;

                System.out.print("Your Name: ");
                String name = sc.nextLine();

                System.out.print("How many tickets? ");
                int tic = sc.nextInt(); sc.nextLine();

                if (tic > seats[tid][sid] || tic <= 0) {
                    System.out.println("Not enough seats!");
                    continue;
                }
                seats[tid][sid] -= tic;
                double total = tic * price[tid][sid];

                System.out.println("\n--- BOOKING ---");
                System.out.println("Name       : " + name);
                System.out.println("Movie Name : " + movie[tid][sid]);
                System.out.println("Time       : " + time[tid][sid]);
                System.out.println("Tickets    : " + tic);
                System.out.println("Total Amt  : Rs." + total);
                System.out.println("Thanks for booking!");

              
                try {
                    String sql = "INSERT INTO bookings(name, theatre, movie, showtime, tickets, total) "
                            + "VALUES (?, ?, ?, ?, ?, ?)";

                    pst = con.prepareStatement(sql);
                    pst.setString(1, name);
                    pst.setString(2, theatre[tid]);
                    pst.setString(3, movie[tid][sid]);
                    pst.setString(4, time[tid][sid]);
                    pst.setInt(5, tic);
                    pst.setDouble(6, total);

                    pst.executeUpdate();

                    System.out.println("Booking Saved to Database!");

                } catch (Exception e) {
                    System.out.println("DB Insert Error: " + e.getMessage());
                }
            }

        } while (ch != 3);

        System.out.println("Thank you!");

        try { con.close(); } catch (Exception e) {}
    }
}
