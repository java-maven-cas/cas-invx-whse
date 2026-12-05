/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ph.com.guanzongroup.cas.invx.whse.validators;

import ph.com.guanzongroup.appdriver.iface.GValidator;

public class DeliveryScheduleValidatorFactory {

    public static GValidator make(String industryId) {
        switch (industryId) {
            case "00": //Mobile Phone & Appliance
                return new DeliveryScheduleValidator();
            case "01": //Motorcycle
                return new DeliveryScheduleValidator();
            case "02": //Vehicle
            case "05":
            case "06":
                return new DeliveryScheduleValidator();
            case "03": //Hospitality
                return new DeliveryScheduleValidator();
            case "04": //Los Pedritos
                return new DeliveryScheduleValidator();
            case "07": //General
            case "08":
            case "09":
            case "10":
                return new DeliveryScheduleValidator();
                
            default: //Main Office
                return new DeliveryScheduleValidator();
        }
    }

}
