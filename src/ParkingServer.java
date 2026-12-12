
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.List;

public class ParkingServer {

    public static void main(String[] args) throws IOException {

        String port = System.getenv("PORT");

int serverPort = (port != null && !port.isEmpty())
        ? Integer.parseInt(port)
        : 8080;

HttpServer server = HttpServer.create(
    new InetSocketAddress(serverPort), 0
);

        server.createContext("/vehicles", exchange -> {

            VehicleDAO vehicleDAO = new VehicleDAO();

            List<Vehicle> vehicles = vehicleDAO.getAllVehicles();

            StringBuilder response = new StringBuilder();

response.append("[");

for (int i = 0; i < vehicles.size(); i++) {

    Vehicle vehicle = vehicles.get(i);

    response.append("{")
            .append("\"vehicleId\":").append(vehicle.getVehicleId()).append(",")
            .append("\"vehicleNumber\":\"").append(vehicle.getVehicleNumber()).append("\",")
            .append("\"vehicleType\":\"").append(vehicle.getVehicleType()).append("\"")
            .append("}");

    if (i < vehicles.size() - 1) {
        response.append(",");
    }
}

response.append("]");

            byte[] responseBytes = response.toString().getBytes();

            exchange.getResponseHeaders().set(
        "Access-Control-Allow-Origin", "*"
);

exchange.getResponseHeaders().set(
        "Content-Type", "application/json; charset=UTF-8"
);

            exchange.sendResponseHeaders(200, responseBytes.length);

            exchange.getResponseBody().write(responseBytes);

            exchange.close();
        });
        
        
        server.createContext("/parking-slots", exchange -> {

            ParkingSlotDAO slotDAO = new ParkingSlotDAO();

            List<ParkingSlot> slots = slotDAO.getAllParkingSlots();

            StringBuilder response = new StringBuilder();

            response.append("[");

            for (int i = 0; i < slots.size(); i++) {

                ParkingSlot slot = slots.get(i);

                response.append("{")
                        .append("\"slotId\":").append(slot.getSlotId()).append(",")
                        .append("\"slotNumber\":\"").append(slot.getSlotNumber()).append("\",")
                        .append("\"slotType\":\"").append(slot.getSlotType()).append("\",")
                        .append("\"occupied\":").append(slot.isOccupied())
                        .append("}");

                if (i < slots.size() - 1) {
                    response.append(",");
                }
            }

            response.append("]");

            byte[] responseBytes = response.toString().getBytes();

            exchange.getResponseHeaders().set(
                    "Access-Control-Allow-Origin", "*"
            );

            exchange.getResponseHeaders().set(
                    "Content-Type", "application/json; charset=UTF-8"
            );

            exchange.sendResponseHeaders(200, responseBytes.length);

            exchange.getResponseBody().write(responseBytes);

            exchange.close();
        });


        server.createContext("/parking-records", exchange -> {

            String sql = """
                    SELECT
                        pr.record_id,
                        v.vehicle_number,
                        ps.slot_number,
                        pr.entry_time,
                        pr.exit_time,
                        pr.parking_fee
                    FROM parking_records pr
                    JOIN vehicles v
                        ON pr.vehicle_id = v.vehicle_id
                    JOIN parking_slots ps
                        ON pr.slot_id = ps.slot_id
                    ORDER BY pr.record_id DESC
                    """;

            StringBuilder response = new StringBuilder();

            response.append("[");

            try (Connection connection = DatabaseConnection.getConnection();
                 PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                boolean first = true;

                while (resultSet.next()) {

                    if (!first) {
                        response.append(",");
                    }

                    first = false;

                    response.append("{")
                            .append("\"recordId\":")
                            .append(resultSet.getInt("record_id"))
                            .append(",")

                            .append("\"vehicleNumber\":\"")
                            .append(resultSet.getString("vehicle_number"))
                            .append("\",")

                            .append("\"slotNumber\":\"")
                            .append(resultSet.getString("slot_number"))
                            .append("\",")

                            .append("\"entryTime\":\"")
                            .append(resultSet.getTimestamp("entry_time"))
                            .append("\",")

                            .append("\"exitTime\":");

                    if (resultSet.getTimestamp("exit_time") == null) {
                        response.append("null");
                    } else {
                        response.append("\"")
                                .append(resultSet.getTimestamp("exit_time"))
                                .append("\"");
                    }

                    response.append(",")
                            .append("\"parkingFee\":")
                            .append(resultSet.getDouble("parking_fee"))
                            .append("}");
                }

                response.append("]");

                byte[] responseBytes = response.toString().getBytes();

                exchange.getResponseHeaders().set(
                        "Access-Control-Allow-Origin", "*"
                );

                exchange.getResponseHeaders().set(
                        "Content-Type", "application/json; charset=UTF-8"
                );

                exchange.sendResponseHeaders(200, responseBytes.length);

                exchange.getResponseBody().write(responseBytes);

            } catch (Exception e) {

                e.printStackTrace();

                byte[] error = "Unable to retrieve parking records."
                        .getBytes();

                exchange.sendResponseHeaders(500, error.length);

                exchange.getResponseBody().write(error);

            } finally {
                exchange.close();
            }
        });


        server.start();

        System.out.println(
                "ParkEase server running at http://localhost:8080"
        );
    }
}
