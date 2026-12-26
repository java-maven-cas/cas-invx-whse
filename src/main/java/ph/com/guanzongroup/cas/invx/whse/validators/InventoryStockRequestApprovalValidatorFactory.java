/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ph.com.guanzongroup.cas.invx.whse.validators;

import ph.com.guanzongroup.appdriver.iface.GValidator;

public class InventoryStockRequestApprovalValidatorFactory {

    public static GValidator make(String industryId) {
        switch (industryId) {
            case "00": //Mobile Phone
                return new InventoryStockRequestApprovalValidator();
            case "01": //Motorcycle
                return new InventoryStockRequestApprovalValidator();
            case "02":
            case "05":
            case "06": //Vehicle
                return new InventoryStockRequestApprovalValidator();
            case "03": //Monarch
                return new InventoryStockRequestApprovalValidator();
            case "04": //Los Pedritos
                return new InventoryStockRequestApprovalValidator();
            case "07":
            case "08":
            case "09": 
            case "10"://General
                return new InventoryStockRequestApprovalValidator();
            default:
                return new InventoryStockRequestApprovalValidator();
        }
    }

}
