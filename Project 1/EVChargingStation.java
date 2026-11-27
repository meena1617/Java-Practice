
import java.util.Scanner;

public class EVChargingStation {

    static Scanner sc = new Scanner(System.in);

    static String[] number = new String[10];
    static String[] model = new String[10];
    static int[] battery = new int[10];
    static int[] target = new int[10];
    static double[] units = new double[10];
    static boolean[] occupied = new boolean[10];
    static boolean[] charging = new boolean[10];

    static int find(String num) {
        for (int i = 0; i < 10; i++) {
            if (occupied[i] && number[i].equalsIgnoreCase(num))
                return i;
        }
        return -1;
    }

    static void register() {
        int slot = -1;

        for (int i = 0; i < 10; i++) {
            if (!occupied[i]) {
                slot = i;
                break;
            }
        }

        if (slot == -1) {
            System.out.println("No slots available!");
            return;
        }

        System.out.print("Vehicle Number: ");
        String num = sc.next();

        if (find(num) != -1) {
            System.out.println("Vehicle already registered!");
            return;
        }

        System.out.print("Vehicle Model: ");
        model[slot] = sc.next();

        System.out.print("Battery Percentage: ");
        int b = sc.nextInt();

        if (b < 0 || b > 100) {
            System.out.println("Invalid battery percentage!");
            return;
        }

        number[slot] = num;
        battery[slot] = b;
        target[slot] = b;
        occupied[slot] = true;

        System.out.println("Vehicle registered in Slot " + (slot + 1));
    }

    static void startCharging() {
        System.out.print("Vehicle Number: ");
        int i = find(sc.next());

        if (i == -1) {
            System.out.println("Vehicle not found!");
            return;
        }

        if (charging[i] || battery[i] == 100) {
            System.out.println("Cannot start charging!");
            return;
        }

        System.out.print("Target Battery: ");
        int t = sc.nextInt();

        if (t <= battery[i] || t > 100) {
            System.out.println("Invalid target!");
            return;
        }

        target[i] = t;
        charging[i] = true;
        System.out.println("Charging started!");
    }

    static void stopCharging() {
        System.out.print("Vehicle Number: ");
        int i = find(sc.next());

        if (i == -1 || !charging[i]) {
            System.out.println("Vehicle not found or not charging!");
            return;
        }

        units[i] += (target[i] - battery[i]) * 40 / 100.0;
        battery[i] = target[i];
        charging[i] = false;

        System.out.println("Charging stopped!");
    }

    static void search() {
        System.out.print("Vehicle Number: ");
        int i = find(sc.next());

        if (i == -1) {
            System.out.println("Vehicle not found!");
            return;
        }

        System.out.println("Model: " + model[i]);
        System.out.println("Slot: " + (i + 1));
        System.out.println("Battery: " + battery[i] + "%");
        System.out.println("Status: " +
                (charging[i] ? "Charging" : "Not Charging"));
    }

    static void displaySlots() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Slot " + (i + 1) + ": " +
                    (!occupied[i] ? "Available" :
                    charging[i] ? "Charging" : "Occupied"));
        }
    }

    static void availableSlots() {
        int count = 0;

        for (int i = 0; i < 10; i++) {
            if (!occupied[i]) {
                System.out.println("Slot " + (i + 1));
                count++;
            }
        }

        System.out.println("Available Slots: " + count);
    }

    static void chargingVehicles() {
        boolean found = false;

        for (int i = 0; i < 10; i++) {
            if (occupied[i] && charging[i]) {
                System.out.println(number[i] + " - " + model[i]);
                found = true;
            }
        }

        if (!found)
            System.out.println("No vehicles charging!");
    }

    static void bill() {
        System.out.print("Vehicle Number: ");
        int i = find(sc.next());

        if (i == -1) {
            System.out.println("Vehicle not found!");
            return;
        }

        if (charging[i]) {
            System.out.println("Stop charging first!");
            return;
        }

        System.out.println("Units: " + units[i] + " kWh");
        System.out.println("Total Bill: Rs. " + (units[i] * 10));
    }

    static void statistics() {
        int occupiedCount = 0, chargingCount = 0;
        double totalUnits = 0;

        for (int i = 0; i < 10; i++) {
            if (occupied[i]) {
                occupiedCount++;
                totalUnits += units[i];
            }

            if (charging[i])
                chargingCount++;
        }

        System.out.println("Total Slots: 10");
        System.out.println("Occupied: " + occupiedCount);
        System.out.println("Available: " + (10 - occupiedCount));
        System.out.println("Charging: " + chargingCount);
        System.out.println("Total Units: " + totalUnits);
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== EV CHARGING STATION =====");
            System.out.println("1. Display Slots");
            System.out.println("2. Register Vehicle");
            System.out.println("3. Start Charging");
            System.out.println("4. Stop Charging");
            System.out.println("5. Search Vehicle");
            System.out.println("6. Available Slots");
            System.out.println("7. Charging Vehicles");
            System.out.println("8. Calculate Bill");
            System.out.println("9. Statistics");
            System.out.println("10. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: displaySlots(); break;
                case 2: register(); break;
                case 3: startCharging(); break;
                case 4: stopCharging(); break;
                case 5: search(); break;
                case 6: availableSlots(); break;
                case 7: chargingVehicles(); break;
                case 8: bill(); break;
                case 9: statistics(); break;
                case 10: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 10);

        sc.close();
    }
}
