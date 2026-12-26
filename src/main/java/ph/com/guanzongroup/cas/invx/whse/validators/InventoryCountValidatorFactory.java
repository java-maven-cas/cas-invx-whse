package ph.com.guanzongroup.cas.invx.whse.validators;

import ph.com.guanzongroup.appdriver.iface.GValidator;

public class InventoryCountValidatorFactory {

    public static GValidator make(String industryId) {
        switch (industryId) {
            case "00": //Mobile Phone
                return new InventoryCountValidator();
            case "01": //Motorcycle
                return new InventoryCountValidator();
            case "02": //Vehicle
            case "05":
            case "06":
                return new InventoryCountValidator();
            case "03": //Monarch
                return new InventoryCountValidator();
            case "04": //Los Pedritos
                return new InventoryCountValidator();
            case "07": //Main Office / General
            case "08":
            case "09":
            case "10":
                return new InventoryCountValidator();

            case "":
                return new InventoryCountValidator();
            default:
                return new InventoryCountValidator();
        }
    }

}
