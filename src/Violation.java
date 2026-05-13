import java.util.*;
public abstract class Violation {

    Driver driver;
    String type;
    int fine;
    boolean isPaid;

    Violation(Driver driver, String type) {
        this.driver = driver;
        this.type = type;
        this.isPaid = false;
    }

    abstract void calculateFine();

    void markPaid() {
        isPaid = true;
    }

    void display() {
        System.out.println(
            "Driver ID: " + driver.driverId +
            ", Name: " + driver.name +
            ", License No: " + driver.licenseNo +
            ", Violation: " + type +
            ", Fine: ₹" + fine +
            ", Status: " + (isPaid ? "Paid" : "Unpaid")
        );
    }
}

class DataManager {
    private ArrayList<Violation> records = new ArrayList<>();

    void addViolation(Violation v) {
        records.add(v);
    }

    ArrayList<Violation> getViolations() {
        return records;
    }
}


class Payment {
    boolean processPayment(Violation v) {
        return true;
    }
}

class SystemClass {

    DataManager dataManager = new DataManager();
    Payment payment = new Payment();

    Admin admin;
    TrafficOfficer officer;

    SystemClass(Admin admin, TrafficOfficer officer) {
        this.admin = admin;
        this.officer = officer;
    }

 
    void recordViolation(Driver driver, String type) {

        Violation v = new Violation(driver, type) {
            void calculateFine() {
                if (type.equals("No Helmet"))
                    fine = 500;
                else if (type.equals("Signal Jump"))
                    fine = 1000;
                else if (type.equals("Over Speed"))
                    fine = 1500;
                else
                    fine = 300;
            }
        };

        v.calculateFine();
        dataManager.addViolation(v);
        System.out.println("\n--- SYSTEM ENTRY ---");
        System.out.println("Admin: " + admin.name + " (ID: " + admin.adminId + ")");
        System.out.println("Officer: " + officer.name + " (Badge: " + officer.badgeNo + ")");
        System.out.println("Violation recorded successfully!");
    }

    void viewViolations(String driverId) {
        for (Violation v : dataManager.getViolations()) {
            if (v.driver.driverId.equals(driverId)) {
                v.display();
            }
        }
    }

    void payFine(String driverId) {
        for (Violation v : dataManager.getViolations()) {
            if (v.driver.driverId.equals(driverId) && !v.isPaid) {
                if (payment.processPayment(v)) {
                    v.markPaid();
                    System.out.println("Payment successful: ₹" + v.fine);
                }
                return;
            }
        }
        System.out.println("No unpaid violations.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Admin admin = new Admin("A101", "Ravi Kumar");

        TrafficOfficer officer =
            new TrafficOfficer("O201", "John Mathew", "B789");

        SystemClass system = new SystemClass(admin, officer);

        while (true) {

            System.out.println("\n1. Record Violation");
            System.out.println("2. View Violations");
            System.out.println("3. Pay Fine");
            System.out.println("4. Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Driver ID: ");
                    String id = sc.nextLine();

                    System.out.print("Driver Name: ");
                    String name = sc.nextLine();

                    System.out.print("License No: ");
                    String license = sc.nextLine();

                    Driver d = new Driver(id, name, license);

                    System.out.print("Violation Type: ");
                    String type = sc.nextLine();

                    system.recordViolation(d, type);
                    break;

                case 2:
                    System.out.print("Driver ID: ");
                    id = sc.nextLine();
                    system.viewViolations(id);
                    break;

                case 3:
                    System.out.print("Driver ID: ");
                    id = sc.nextLine();
                    system.payFine(id);
                    break;

                case 4:
                    sc.close();
                    return;
            }
        }
    }
}
