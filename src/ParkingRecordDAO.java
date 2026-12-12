
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ParkingRecordDAO {

    // CREATE
    public void addParkingRecord(ParkingRecord record) {

        String sql = """
                INSERT INTO parking_records
                (record_id, vehicle_id, slot_id, entry_time,
                 exit_time, parking_fee)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, record.getRecordId());
            statement.setInt(2, record.getVehicle().getVehicleId());
            statement.setInt(3, record.getParkingSlot().getSlotId());
            statement.setTimestamp(4,
                    Timestamp.valueOf(record.getEntryTime()));

            if (record.getExitTime() == null) {
                statement.setNull(5, java.sql.Types.TIMESTAMP);
            } else {
                statement.setTimestamp(5,
                        Timestamp.valueOf(record.getExitTime()));
            }

            statement.setDouble(6, record.getParkingFee());

            statement.executeUpdate();

            System.out.println("Parking record saved successfully.");

        } catch (Exception e) {
            System.out.println("Error adding parking record.");
            e.printStackTrace();
        }
    }

    // READ
    public List<String> getAllParkingRecords() {

        List<String> records = new ArrayList<>();

        String sql = """
                SELECT * FROM parking_records
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                String record = "Record ID: "
                        + resultSet.getInt("record_id")
                        + ", Vehicle ID: "
                        + resultSet.getInt("vehicle_id")
                        + ", Slot ID: "
                        + resultSet.getInt("slot_id")
                        + ", Entry Time: "
                        + resultSet.getTimestamp("entry_time")
                        + ", Exit Time: "
                        + resultSet.getTimestamp("exit_time")
                        + ", Fee: ₹"
                        + resultSet.getDouble("parking_fee");

                records.add(record);
            }

        } catch (Exception e) {
            System.out.println("Error retrieving parking records.");
            e.printStackTrace();
        }

        return records;
    }

    // UPDATE
    public void completeParking(int recordId,
                                java.time.LocalDateTime exitTime,
                                double parkingFee) {

        String sql = """
                UPDATE parking_records
                SET exit_time = ?, parking_fee = ?
                WHERE record_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setTimestamp(1, Timestamp.valueOf(exitTime));
            statement.setDouble(2, parkingFee);
            statement.setInt(3, recordId);

            statement.executeUpdate();

            System.out.println("Parking record updated successfully.");

        } catch (Exception e) {
            System.out.println("Error updating parking record.");
            e.printStackTrace();
        }
    }
}
