package ph.com.guanzongroup.cas.invx.whse.services;

import org.guanzon.appdriver.base.GRiderCAS;
import org.guanzon.appdriver.base.LogWrapper;
import ph.com.guanzongroup.cas.invx.whse.StockRequest;

/**
 * Creates the stock request controller, set up as cas-inv-warehouse's
 * InvWarehouseControllers did (branch of the user, entry numbers verified, no
 * parent). Each call gives a new controller (cas-inv-warehouse kept one per
 * factory). Only the stock request is here.
 */
public class InvWarehouseControllers {

    private final GRiderCAS poGRider;
    private final LogWrapper poLogWrapper;

    public InvWarehouseControllers(GRiderCAS applicationDriver, LogWrapper logWrapper) {
        poGRider = applicationDriver;
        poLogWrapper = logWrapper;
    }

    public StockRequest StockRequest() {
        if (poGRider == null) {
            if (poLogWrapper != null) {
                poLogWrapper.severe("InvWarehouseControllers.StockRequest: Application driver is not set.");
            }
            return null;
        }

        StockRequest loController = new StockRequest();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }
}
