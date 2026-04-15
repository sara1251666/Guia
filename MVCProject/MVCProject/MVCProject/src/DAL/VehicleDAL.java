package DAL;

import Model.Vehicle;

import java.util.ArrayList;

public class VehicleDAL {
    private ArrayList<Vehicle> vehicleList;

    public VehicleDAL() {
        vehicleList = new ArrayList<>();

        Vehicle v1 = new Vehicle("carro", 2020, "QF-19-TU");
        vehicleList.add(v1);

        Vehicle v2 = new Vehicle("mota", 2001, "AB-21-XZ");
        vehicleList.add(v2);

        Vehicle v3 = new Vehicle("carro", 1999, "AA-09-TB");
        vehicleList.add(v3);
    }

    public Vehicle AddVehicle(Vehicle v) {
        try {
            vehicleList.add(v);
            return v;
        }
        catch (Exception ex) {
            System.out.println("Only for Developers.... Exception: " + ex.getMessage());
        }
        return null;
    }

    public Vehicle SearchVehicleByPlateNumber(String plateNumber) {
        boolean found = false;
        Vehicle v = null;
        for (int i = 0; i < vehicleList.size() && found == false; i++) {
            if(vehicleList.get(i).GetPlateNumber().equalsIgnoreCase(plateNumber)){
                found = true;
                v = vehicleList.get(i);
            }
        }
        return v;
    }
}
