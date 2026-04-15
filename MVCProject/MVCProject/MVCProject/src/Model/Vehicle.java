/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

/**
 *
 * @author vitor.cunha
 */
public class Vehicle {
    private String _vType;
    private int _Year;
    private String _PlateNumber;
    
    public Vehicle(String vType, int year, String plateNumber){
        this._vType = vType;
        this._Year = year;
        this._PlateNumber = plateNumber;
    }

    public String GetType() {
        return _vType;
    }

    public int GetYear() {
        return _Year;
    }

    public String GetPlateNumber() {
        return _PlateNumber;
    }
}
