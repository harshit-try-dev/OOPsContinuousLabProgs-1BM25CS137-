interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int hours;

    VehicleParking(String vehicleNumber, String vehicleType, int hours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.hours = hours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (hours <= 2) {
            return hours * 20;
        }
        return 2 * 20 + (hours - 2) * 10;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + hours);
        System.out.println("Total Charge   : Rs. " + calculateCharge() + "\n");
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (hours <= 2) {
            return hours * 50;
        }
        return 2 * 50 + (hours - 2) * 30;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + hours);
        System.out.println("Total Charge   : Rs. " + calculateCharge() + "\n");
    }
}

public class ParkingChargeDemo {
    public static void main(String[] args) {
        ParkingCharge p;

        p = new TwoWheeler("KA01AB1234", 5);
        p.displayParkingDetails();

        p = new FourWheeler("KA05MN5678", 4);
        p.displayParkingDetails();
    }
}
