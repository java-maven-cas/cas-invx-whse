/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ph.com.guanzongroup.cas.invx.whse.validators;

import ph.com.guanzongroup.appdriver.iface.GValidator;

public class InventoryIssuanceValidatorFactory {

    public static GValidator make(String industryId) {
        switch (industryId) {
            case "00": //Mobile Phone
                return new InventoryStockIssuanceValidator();
            case "01": //Motorcycle
                return new InventoryStockIssuanceValidator();
            case "02": //Vehicle
            case "05":
            case "06":
                return new InventoryStockIssuanceValidator();
            case "03": //Monarch
                return new InventoryStockIssuanceValidator();
            case "04": //Los Pedritos
                return new InventoryStockIssuanceValidator();
            case "07": //Main Office / General
            case "08":
            case "09":
            case "10":
                return new InventoryStockIssuanceValidator();

            case "":
                return new InventoryStockIssuanceValidator();
            default:
                return new InventoryStockIssuanceValidator();
        }
    }

}
