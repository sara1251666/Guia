/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;

import Controller.VehicleController;
import Model.OperationResult;
import Model.Vehicle;
import java.util.Scanner;

/**
 *
 * @author vitor.cunha
 */
public class VehicleView {

    private VehicleController vc = new VehicleController();
    
    public void Menu() {

        int option = -1;
        while (option != 0) {
            System.out.println("**** Menu ****");
            System.out.println("1 - Adicionar veiculo");
            System.out.println("2 - Indica o tipo atraves de matricula");
            System.out.println("0 - SAIR");

            Scanner sc = new Scanner(System.in);

            option = sc.nextInt();

            switch (option) {
                case 1:
                    String vType = "";
                    boolean isOk = false;
                    while (!isOk) {
                        System.out.println("Tipo: ");
                        vType = sc.next();
                        if (!vType.equalsIgnoreCase("mota") && !vType.equalsIgnoreCase("carro")) {
                            System.out.println("Por favor, introduza uma mota ou carro!");
                        } else {
                            isOk = true;
                        }
                    }

                    System.out.println("Ano: ");
                    String year = sc.next();
                    System.out.println("Matricula: ");
                    String plateNumber = sc.next();
                    OperationResult res = vc.AddVehicle(vType, year, plateNumber);
                    if (res.success)
                        System.out.println("Ok! Veiculo adicionado!");
                    else
                        System.out.println(res.errorMessage);
                    break;
                case 2:
                    System.out.println("Matricula: ");
                    String plateNumberSearch = sc.next();
                    OperationResult resu = vc.SearchVehicleByPlateNumber(plateNumberSearch);
                    if (!resu.success)
                        System.out.println(resu.errorMessage);
                    else {
                        String resultType = "Não definido!";
                        if (resu.object instanceof Vehicle) {
                            Vehicle v = (Vehicle) resu.object;
                            resultType = v.GetType();
                        }
                        System.out.println("Encontrado! É do tipo: " + resultType);
                    }
                    break;
            }
        }
    }
}
