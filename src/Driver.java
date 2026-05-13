public class Driver {
    String driverId;
    String name;
    String licenseNo;

    Driver(String driverId, String name, String licenseNo) {
        this.driverId = driverId;
        this.name = name;
        this.licenseNo = licenseNo;
    }
}


class TrafficOfficer {
    String officerId;
    String name;
    String badgeNo;

    TrafficOfficer(String officerId, String name, String badgeNo) {
        this.officerId = officerId;
        this.name = name;
        this.badgeNo = badgeNo;
    }
}

class Admin {
    String adminId;
    String name;

    Admin(String adminId, String name) {
        this.adminId = adminId;
        this.name = name;
    }
}