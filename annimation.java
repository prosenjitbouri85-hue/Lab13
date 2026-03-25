import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class annimation extends JPanel implements Runnable {

    int x = 50, y = 50;
    int step = 5;
    int direction = 0;

    String[] messages = {"Welcome", "Enjoy", "Thanks", "Visit Again"};
    int msgIndex = 0;

    public annimation() {
        Thread t = new Thread(this);
        t.start();
    }

    public void run() {
        while (true) {

            // Square movement
            if (direction == 0) x += step;
            else if (direction == 1) y += step;
            else if (direction == 2) x -= step;
            else if (direction == 3) y -= step;

            if (x >= 300) direction = 1;
            if (y >= 300) direction = 2;
            if (x <= 50) direction = 3;
            if (y <= 50) direction = 0;

            // Change message
            msgIndex = (msgIndex + 1) % messages.length;

            repaint();

            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw moving box
        g.setColor(Color.BLUE);
        g.fillRect(x, y, 50, 50);

        // Display message
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.setColor(Color.RED);
        g.drawString(messages[msgIndex], 120, 30);
    }

    // JDBC method to display student records
    public static void showRecords() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb", "root", "password"
            );

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            System.out.println("Roll\tName\tMarks");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("roll") + "\t" +
                                rs.getString("name") + "\t" +
                                rs.getInt("marks")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        // Show DB records in console
        showRecords();

        // Swing UI
        JFrame frame = new JFrame("Combined Application");
        annimation panel = new annimation();

        frame.add(panel);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

