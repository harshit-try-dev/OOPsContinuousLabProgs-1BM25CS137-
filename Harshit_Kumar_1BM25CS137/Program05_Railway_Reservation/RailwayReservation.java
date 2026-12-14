import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private boolean[] seats = new boolean[11];

    void reserveSeat(int seat) throws SeatAlreadyBookedException {
        if (seat < 1 || seat > 10) {
            throw new IllegalArgumentException("Invalid seat number.");
        }
        if (seats[seat]) {
            throw new SeatAlreadyBookedException("Seat " + seat + " is already booked.");
        }
        seats[seat] = true;
        System.out.println("Seat " + seat + " reserved successfully.");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        for (int i = 1; i <= 4; i++) {
            try {
                System.out.print("\nEnter seat number (1-10): ");
                r.reserveSeat(sc.nextInt());
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a number only.");
                sc.next();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SeatAlreadyBookedException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Transaction completed.");
            }
        }
        sc.close();
    }
}
