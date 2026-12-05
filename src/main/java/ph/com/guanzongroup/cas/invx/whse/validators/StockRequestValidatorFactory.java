package ph.com.guanzongroup.cas.invx.whse.validators;

import ph.com.guanzongroup.appdriver.iface.GValidator;

/** The stock request validator of an industry (same industries as cas-inv-warehouse). */
public class StockRequestValidatorFactory {

    public static GValidator make(String industryId) {
        switch (industryId) {
            case "00": //Mobile Phone
            case "01": //Motorcycle
            case "02": //Vehicle
            case "03": //Hospitality
            case "04": //Los Pedritos
                return new StockRequestValidator(true);
            default: //General
                return new StockRequestValidator(false);
        }
    }
}
