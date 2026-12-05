package ph.com.guanzongroup.cas.invx.whse.services;

import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.base.LogWrapper;
import ph.com.guanzongroup.cas.invx.whse.InvAdjustment;
import ph.com.guanzongroup.cas.invx.whse.InventoryCount;
import ph.com.guanzongroup.cas.invx.whse.StockRequest;

/**
 * Creates the stock request and inventory count controllers, set up as cas-inv-warehouse's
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

    public InventoryCount InventoryCount() {
        if (poGRider == null) {
            if (poLogWrapper != null) {
                poLogWrapper.severe("InvWarehouseControllers.InventoryCount: Application driver is not set.");
            }
            return null;
        }

        InventoryCount loController = new InventoryCount();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    /** Inventory adjustment (cas-inv's InvControllers.InventoryAdjustment); a new object per call. */
    public InvAdjustment InventoryAdjustment() {
        if (poGRider == null) {
            if (poLogWrapper != null) {
                poLogWrapper.severe("InvWarehouseControllers.InventoryAdjustment: Application driver is not set.");
            }
            return null;
        }

        InvAdjustment loController = new InvAdjustment();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setWithParent(false);
        loController.setVerifyEntryNo(true);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }
}
