package ph.com.guanzongroup.cas.invx.whse.services;

import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.base.LogWrapper;
import ph.com.guanzongroup.cas.invx.whse.DeliverySchedule;
import ph.com.guanzongroup.cas.invx.whse.InventoryRequestApproval;
import ph.com.guanzongroup.cas.invx.whse.InventoryStockIssuance;
import ph.com.guanzongroup.cas.invx.whse.InventoryStockIssuanceNeo;

/**
 * Creates the delivery and issuance controllers (stock issuance, request
 * approval, delivery schedule), set up as cas-inv-warehouse's
 * DeliveryIssuanceControllers did, with the same method names. Each call gives
 * a new controller: the old factory kept one per factory, so hold on to the one
 * you work with.
 */
public class DeliveryIssuanceControllers {

    private final GRiderCAS poGRider;
    private final LogWrapper poLogWrapper;

    public DeliveryIssuanceControllers(GRiderCAS applicationDriver, LogWrapper logWrapper) {
        poGRider = applicationDriver;
        poLogWrapper = logWrapper;
    }

    public InventoryStockIssuanceNeo InventoryStockIssuanceNeo() {
        if (!driverSet("InventoryStockIssuanceNeo")) {
            return null;
        }
        InventoryStockIssuanceNeo loController = new InventoryStockIssuanceNeo();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    public InventoryStockIssuance InventoryStockIssuance() {
        if (!driverSet("InventoryStockIssuance")) {
            return null;
        }
        InventoryStockIssuance loController = new InventoryStockIssuance();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    public InventoryRequestApproval InventoryRequestApproval() {
        if (!driverSet("InventoryRequestApproval")) {
            return null;
        }
        InventoryRequestApproval loController = new InventoryRequestApproval();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    public DeliverySchedule DeliverySchedule() {
        if (!driverSet("DeliverySchedule")) {
            return null;
        }
        DeliverySchedule loController = new DeliverySchedule();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(false);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    private boolean driverSet(String fsName) {
        if (poGRider == null && poLogWrapper != null) {
            poLogWrapper.severe("DeliveryIssuanceControllers." + fsName + ": Application driver is not set.");
        }
        return poGRider != null;
    }
}
