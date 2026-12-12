
import java.time.LocalDateTime;
import java.util.List;

public class ParkingRecordDatabaseTest {

    public static void main(String[] args) {

        ParkingRecordDAO recordDAO = new ParkingRecordDAO();

        Vehicle vehicle = new Vehicle(
                1,
                "KA01ZZ9999",
                "Car"
        );

        ParkingSlot slot = new ParkingSlot(
                1,
                "A1",
                "Car"
        );

        LocalDateTime entryTime = LocalDateTime.now();

        ParkingRecord record = new ParkingRecord(
                1,
                vehicle,
                slot,
                entryTime
        );

        // CREATE
        recordDAO.addParkingRecord(record);

        // READ
        System.out.println("\n--- Parking Records ---");

        List<String> records = recordDAO.getAllParkingRecords();

        for (String r : records) {
            System.out.println(r);
        }

        // UPDATE
        System.out.println("\n--- Completing Parking ---");

        recordDAO.completeParking(
                1,
                LocalDateTime.now(),
                100.0
        );

        // READ AGAIN
        System.out.println("\n--- Updated Parking Records ---");

        records = recordDAO.getAllParkingRecords();

        for (String r : records) {
            System.out.println(r);
        }
    }
}

