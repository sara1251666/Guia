package BLL;

import DAL.VehicleDAL;
import Model.OperationResult;
import Model.Vehicle;

import java.util.ArrayList;
import Common.Utils;

public class VehicleRepository {

    private VehicleDAL vDAL;

    public VehicleRepository() {
        vDAL = new VehicleDAL();
    }

    public Vehicle AddVehicle(String vType, String yearStr, String plateNumber)  {
        int year = GetVehicleYear(yearStr);
        if(this.SearchVehicleByPlateNumber(plateNumber) == null && year > 0){
            Vehicle v = new Vehicle(vType, year, plateNumber);
            return vDAL.AddVehicle(v);
        }
        return null;
    }

    public Vehicle SearchVehicleByPlateNumber(String plateNumber){
        return vDAL.SearchVehicleByPlateNumber(plateNumber);
    }

    public boolean LicencePlateValidation(String plateNumber) {
        return Utils.LicencePlateValidation(plateNumber);
    }

    public int GetVehicleYear(String yearStr) {
        boolean validYear = Utils.ValidateYear(yearStr);

        if (validYear) {
            int year = Integer.parseInt(yearStr);
            if (year >= 1980 && year <= 2026) {
                return year;
            }
            else {
                return 0;
            }
        }
        else {
            return 0;
        }
    }

}
