import java.sql.*;
import java.util.Scanner;
class Main{
    private static String url = "jdbc:mysql://localhost:3306/hotel";
    private static String user = "root";
    private static String pass = "Hari@426850";
    public static void main(String[] args) throws ClassNotFoundException {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection connection = DriverManager.getConnection(url,user,pass);
            while(true){
                System.out.println();
                System.out.println("######HOTEL MANAGEMENT SYSTEM######");
                Scanner scanner = new Scanner(System.in);
                System.out.println("1. Reserve a room");
                System.out.println("2. View Reservation");
                System.out.println("3. Get Room Number");
                System.out.println("4. Update Reservation");
                System.out.println("5. Delete Reservation");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        reserveRoom(connection, scanner);
                        break;
                    case 2:
                        viewReservation(connection);
                        break;
                    case 3:
                        getRoomNumber(connection, scanner);
                        break;
                    case 4:
                        updateReservation(connection, scanner);
                        break;
                    case 5:
                        deleteReservation(connection, scanner);
                        break;
                    case 0:
                        exit();
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                        break;
                }
            }
        } catch (SQLException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    private static void reserveRoom(Connection connection,Scanner scanner) throws SQLException{
        System.out.println("Enter guest name: ");
        String name=scanner.next();
        scanner.nextLine();
        System.out.println("Enter contact number: ");
        String num = scanner.next();
        System.out.println("Enter room number to allot: ");
        int rnum =scanner.nextInt();
        String sql = "INSERT INTO reservation (name, room_number, contact_number) " +
                "VALUES ('" + name + "', " + rnum + ", '" + num + "')";
        try{
            Statement stmt = connection.createStatement();
            int raffected = stmt.executeUpdate(sql);
            if(raffected>0){
                System.out.println("Guest: "+name+" is successfully added");
            }
            else{
                System.out.println("Please verify again!!!");
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
    private static void viewReservation(Connection con) throws SQLException{
        try{
            Statement stmt = con.createStatement();
            String sql = "select * from reservation";
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("||||||||||||||||||||||||||||||||||||||||||");
            System.out.println();
            while(rs.next()){
                System.out.println("=********************************=");
                System.out.println("Registration number is: "+rs.getInt("reservation_id"));
                System.out.println("Guest name: "+rs.getString("name"));
                System.out.println("Room number alloted: "+rs.getInt("room_number"));
                System.out.println("Contact number: "+rs.getInt("contact_number"));
                System.out.println("Registration done on: "+rs.getTimestamp("reservatio_date").toString());
            }
            System.out.println("=********************************=");
                System.out.println();
            System.out.println("|||||||||||||||||||||||||||||||||||||||||||");
            stmt.close();
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private static void getRoomNumber(Connection connection,Scanner scanner) throws SQLException{
        System.out.println("Enter registration number: ");
        int rnum = scanner.nextInt();
        System.out.println("Enter Guest name: ");
        String name = scanner.next();
        System.out.println("Enter contact number: ");
        String cnum = scanner.next();
        String sql = "SELECT room_number FROM reservation " +
                "WHERE reservation_id = " + rnum +
                " AND name = '" + name + "'";
        try{
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            if(rs.next()){
                int r_number = rs.getInt("room_number");
                System.out.println("Guest name: "+name+" is alloted room number: "+r_number);
            }else{
                System.out.println("Not found");
            }
            stmt.close();
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private static void updateReservation(Connection connection,Scanner scanner) throws SQLException{
        System.out.println("Enter reservation id: ");
        int rid = scanner.nextInt();
        System.out.println("Enter guest name: ");
        String gname = scanner.next();
        System.out.println("Enter room number: ");
        int rnum = scanner.nextInt();
        System.out.println("Enter contact number: ");
        String cnum = scanner.next();
        String sql = "UPDATE reservation SET name = '" + gname + "', " +
                "room_number = " + rnum + ", " +
                "contact_number = '" + cnum + "' " +
                "WHERE reservation_id = " + rid;
        try{
            Statement stmt = connection.createStatement();
            int raffected = stmt.executeUpdate(sql);
            if(raffected>0){
                System.out.println("Changes made!!!");
            }else{
                System.out.println("Please try again!!!");
            }
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private static boolean reservationExists(Connection connection, int reservationId) {
        try {
            String sql = "SELECT reservation_id FROM reservation WHERE reservation_id = " + reservationId;

            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(sql)) {

                return resultSet.next(); // If there's a result, the reservation exists
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    private static void deleteReservation(Connection connection,Scanner scanner) throws SQLException{
        try {
            System.out.println("Enter the reservation id of the guest: ");
            int rid = scanner.nextInt();
            if(!reservationExists(connection,rid)){
                System.out.println("Check the entered ID again");return;
            }else{
                String sql = "delete from reservation where reservation_id="+rid;
                Statement stmt = connection.createStatement();
                int raffected = stmt.executeUpdate(sql);
                if(raffected>0){
                    System.out.println("Registration deleted!!!");
                }else{
                    System.out.println("Cannot delte please check!!");
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static void exit() throws InterruptedException {
        System.out.print("Exiting System");
        int i = 3;
        while (i != 0) {
            System.out.print(".");
            Thread.sleep(500);
            i--;
        }
        System.out.println();
        System.out.println("ThankYou For Using Hotel Reservation System!!!");
    }
}
