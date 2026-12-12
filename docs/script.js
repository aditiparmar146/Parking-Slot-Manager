
// ======================================
// LOAD REGISTERED VEHICLES
// ======================================

async function loadVehicles() {

    const tableBody = document.getElementById("vehicle-table-body");
    const vehicleCount = document.getElementById("vehicle-count");

    try {

        const response = await fetch("http://localhost:8080/vehicles");

        if (!response.ok) {
            throw new Error("Failed to fetch vehicles");
        }

        const vehicles = await response.json();

        vehicleCount.textContent = vehicles.length;
        tableBody.innerHTML = "";

        if (vehicles.length === 0) {

            tableBody.innerHTML =
                '<tr><td colspan="3">No vehicles registered.</td></tr>';

        } else {

            vehicles.forEach(vehicle => {

                const row = document.createElement("tr");

                const idCell = document.createElement("td");
                idCell.textContent = vehicle.vehicleId;

                const numberCell = document.createElement("td");
                numberCell.textContent = vehicle.vehicleNumber;

                const typeCell = document.createElement("td");
                typeCell.textContent = vehicle.vehicleType;

                row.appendChild(idCell);
                row.appendChild(numberCell);
                row.appendChild(typeCell);

                tableBody.appendChild(row);

            });
        }

        console.log("Vehicles loaded successfully!");

    } catch (error) {

        console.error("Error loading vehicles:", error);

    }
}


// ======================================
// LOAD PARKING SLOTS
// ======================================

async function loadParkingSlots() {

    const tableBody = document.getElementById("parking-slots-table-body");

    try {

        const response = await fetch("http://localhost:8080/parking-slots");

        if (!response.ok) {
            throw new Error("Failed to fetch parking slots");
        }

        const slots = await response.json();

        const totalSlots = slots.length;

        const occupiedSlots = slots.filter(
            slot => slot.occupied
        ).length;

        const availableSlots = totalSlots - occupiedSlots;

        document.getElementById("total-slots").textContent = totalSlots;

        document.getElementById("occupied-slots").textContent =
            occupiedSlots;

        document.getElementById("available-slots").textContent =
            availableSlots;

        tableBody.innerHTML = "";

        if (slots.length === 0) {

            tableBody.innerHTML =
                '<tr><td colspan="4">No parking slots available.</td></tr>';

        } else {

            slots.forEach(slot => {

                const row = document.createElement("tr");

                const idCell = document.createElement("td");
                idCell.textContent = slot.slotId;

                const numberCell = document.createElement("td");
                numberCell.textContent = slot.slotNumber;

                const typeCell = document.createElement("td");
                typeCell.textContent = slot.slotType;

                const statusCell = document.createElement("td");
                statusCell.textContent =
                    slot.occupied ? "Occupied" : "Available";

                row.appendChild(idCell);
                row.appendChild(numberCell);
                row.appendChild(typeCell);
                row.appendChild(statusCell);

                tableBody.appendChild(row);

            });
        }

        console.log("Parking slots loaded successfully!");

    } catch (error) {

        console.error("Error loading parking slots:", error);

    }
}


// ======================================
// LOAD PARKING RECORDS
// ======================================

async function loadParkingRecords() {

    const tableBody = document.getElementById(
        "parking-records-table-body"
    );

    try {

        const response = await fetch(
            "http://localhost:8080/parking-records"
        );

        if (!response.ok) {
            throw new Error("Failed to fetch parking records");
        }

        const records = await response.json();

        tableBody.innerHTML = "";

        if (records.length === 0) {

            tableBody.innerHTML =
                '<tr><td colspan="6">No parking records found.</td></tr>';

        } else {

            records.forEach(record => {

                const row = document.createElement("tr");

                const recordIdCell = document.createElement("td");
                recordIdCell.textContent = record.recordId;

                const vehicleCell = document.createElement("td");
                vehicleCell.textContent = record.vehicleNumber;

                const slotCell = document.createElement("td");
                slotCell.textContent = record.slotNumber;

                const entryCell = document.createElement("td");
                entryCell.textContent = record.entryTime || "-";

                const exitCell = document.createElement("td");
                exitCell.textContent = record.exitTime || "Not exited";

                const feeCell = document.createElement("td");
                feeCell.textContent = "₹" + record.parkingFee;

                row.appendChild(recordIdCell);
                row.appendChild(vehicleCell);
                row.appendChild(slotCell);
                row.appendChild(entryCell);
                row.appendChild(exitCell);
                row.appendChild(feeCell);

                tableBody.appendChild(row);

            });
        }

        console.log("Parking records loaded successfully!");

    } catch (error) {

        console.error("Error loading parking records:", error);

        tableBody.innerHTML =
            '<tr><td colspan="6">Unable to load parking records.</td></tr>';

    }
}


// ======================================
// LOAD ALL DASHBOARD DATA
// ======================================

loadVehicles();
loadParkingSlots();
loadParkingRecords();
