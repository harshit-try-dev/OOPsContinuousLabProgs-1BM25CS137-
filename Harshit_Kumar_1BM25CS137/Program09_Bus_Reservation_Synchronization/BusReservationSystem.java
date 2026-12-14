class BusReservation {
    private boolean seatAvailable = true;

    void bookWithoutSync(String customer) {
        if (seatAvailable) {
            pause();
            seatAvailable = false;
            System.out.println("Seat booked for " + customer);
        } else {
            System.out.println("Sorry " + customer + ", seat already booked.");
        }
    }

    synchronized void bookWithSync(String customer) {
        bookWithoutSync(customer);
    }

    private void pause() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    boolean useSync;

    Customer(BusReservation bus, String name, boolean useSync) {
        super(name);
        this.bus = bus;
        this.useSync = useSync;
    }

    public void run() {
        if (useSync) {
            bus.bookWithSync(getName());
        } else {
            bus.bookWithoutSync(getName());
        }
    }
}

public class BusReservationSystem {
    static void simulate(boolean useSync) throws InterruptedException {
        BusReservation bus = new BusReservation();
        Customer c1 = new Customer(bus, "Customer 1", useSync);
        Customer c2 = new Customer(bus, "Customer 2", useSync);
        Customer c3 = new Customer(bus, "Customer 3", useSync);
        c1.start();
        c2.start();
        c3.start();
        c1.join();
        c2.join();
        c3.join();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Without Synchronization (Race Condition) ---");
        simulate(false);

        System.out.println("\n--- With Synchronization ---");
        simulate(true);
    }
}
