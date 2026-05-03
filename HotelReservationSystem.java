import java.util.InputMismatchException;
import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rooms = 5;
        int choice = 0;
        int roomNo;

        System.out.println("=================================");
        System.out.println("    HOTEL RESERVATION SYSTEM");
        System.out.println("=================================");

        do {
            try {
                System.out.println("\n1. View Available Rooms");
                System.out.println("2. Book Room");
                System.out.println("3. Cancel Booking");
                System.out.println("4. Exit");
                System.out.print("Enter Choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Available Rooms: " + rooms);
                        break;

                    case 2:
                        if (rooms > 0) {

                            System.out.print("Enter Room Number to Book: ");
                            roomNo = sc.nextInt();

                            if (roomNo <= 0) {
                                System.out.println("Invalid Room Number!");
                                break;
                            }

                            rooms--;
                            System.out.println("Room " + roomNo + " Booked Successfully!");
                        } else {
                            System.out.println("No Rooms Available!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter Room Number to Cancel: ");
                        roomNo = sc.nextInt();

                        if (roomNo <= 0) {
                            System.out.println("Invalid Room Number!");
                            break;
                        }

                        rooms++;
                        System.out.println("Room " + roomNo + " Booking Cancelled!");
                        break;

                    case 4:
                        System.out.println("Exiting... Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice! Please enter 1 to 4.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter numbers only.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Unexpected Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 4);

        sc.close();
    }
}