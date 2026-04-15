/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import BLL.VehicleRepository;
import Model.OperationResult;
import Model.Vehicle;

import java.util.ArrayList;

/**
 *
 * @author vitor.cunha
 */
public class VehicleController {

    private VehicleRepository vr;
    
    public VehicleController(){
        vr = new VehicleRepository();
    }

    public OperationResult AddVehicle(String vType, String year, String plateNumber) {
        OperationResult result = new OperationResult();
        try {
            if (vType.equalsIgnoreCase("mota") || vType.equalsIgnoreCase("carro")) {
                int yearValidation = vr.GetVehicleYear(year);
                if (yearValidation > 0) {
                    boolean licPlateValidation = vr.LicencePlateValidation(plateNumber);
                    if (licPlateValidation) {
                        Vehicle v = vr.AddVehicle(vType, year, plateNumber);
                        if (v != null) {
                            result.object = v;
                            result.success = true;
                        } else {
                            result.errorMessage = "Matricula já existe no sistema";
                            result.success = false;
                        }
                    } else {
                        result.errorMessage = "Matricula inválida! Deve respeitar o seguinte formato AA-00-AA";
                        result.success = false;
                    }
                } else {
                    result.errorMessage = "O intervalo do ano deve estar entre 1980 e 2026!";
                    result.success = false;
                }
            } else {
                result.errorMessage = "Tipo de veiculo não suportado!";
                result.success = false;
            }
        }
        catch (Exception ex) {
            System.out.println("Only for Developers.... Exception: " + ex.getMessage());
            result.errorMessage = "Não foi possível criar um veiculo!";
            result.success = false;
        }

        return result;
    }

    public OperationResult SearchVehicleByPlateNumber(String plateNumber) {
        OperationResult result = new OperationResult();
        try {
            if(plateNumber.equalsIgnoreCase("") == false) {
                if (vr.LicencePlateValidation(plateNumber)) {
                    Vehicle v = vr.SearchVehicleByPlateNumber(plateNumber);
                    if (v != null) {
                        result.success = true;
                        result.object = v;
                    }
                    else {
                        result.errorMessage = "Matricula não encontrada!";
                        result.success = false;
                    }
                }
                else {
                    result.errorMessage = "Matricula deve ter o formato AA-00-AA!";
                    result.success = false;
                }
            }
            else {
                result.errorMessage = "Matricula deve estar preenchida!";
                result.success = false;
            }
        }
        catch (Exception ex) {
            System.out.println("Only for Developers.... Exception: " + ex.getMessage());
            result.errorMessage = "Não foi possível pesquisar um veiculo!";
            result.success = false;
        }

        return result;
    }
    
}
