package ph.com.guanzongroup.cas.invx.whse.services;

import ph.com.guanzongroup.appdriver.agent.services.Model;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.base.LogWrapper;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Cluster_Delivery_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Cluster_Delivery_Master;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Delivery_Schedule_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Delivery_Schedule_Master;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inventory_Transfer_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inventory_Transfer_Detail_Expiration;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inventory_Transfer_Master;

/**
 * Creates the delivery schedule, inventory transfer and cluster delivery models
 * (same method names, metadata and tables as cas-inv-warehouse's
 * DeliveryIssuanceModels). Each call gives a new model: the old factory kept
 * one per factory.
 */
public class DeliveryIssuanceModels {

    private final GRiderCAS poGRider;
    private LogWrapper poLogWrapper;

    public DeliveryIssuanceModels(GRiderCAS applicationDriver) {
        poGRider = applicationDriver;
    }

    public LogWrapper getLogWrapper() {
        return poLogWrapper;
    }

    public void setLogWrapper(LogWrapper logWrapper) {
        poLogWrapper = logWrapper;
    }

    public Model_Delivery_Schedule_Master DeliverySchedule() {
        return init(new Model_Delivery_Schedule_Master(), "DeliverySchedule", "Model_Delivery_Schedule_Master", "Delivery_Schedule_Master");
    }

    public Model_Delivery_Schedule_Detail DeliveryScheduleDetail() {
        return init(new Model_Delivery_Schedule_Detail(), "DeliveryScheduleDetail", "Model_Delivery_Schedule_Detail", "Delivery_Schedule_Detail");
    }

    public Model_Inventory_Transfer_Master InventoryTransferMaster() {
        return init(new Model_Inventory_Transfer_Master(), "InventoryTransferMaster", "Model_Inv_Transfer_Master", "Inv_Transfer_Master");
    }

    public Model_Inventory_Transfer_Detail InventoryTransferDetail() {
        return init(new Model_Inventory_Transfer_Detail(), "InventoryTransferDetail", "Model_Inv_Transfer_Detail", "Inv_Transfer_Detail");
    }

    public Model_Inventory_Transfer_Detail_Expiration InventoryTransferDetailExpiration() {
        return init(new Model_Inventory_Transfer_Detail_Expiration(), "InventoryTransferDetailExpiration", "Model_Inv_Transfer_Detail_Expiration", "Inv_Transfer_Detail_Expiration");
    }

    public Model_Cluster_Delivery_Master InventoryClusterDeliveryMaster() {
        return init(new Model_Cluster_Delivery_Master(), "InventoryClusterDeliveryMaster", "Model_Cluster_Delivery_Master", "Cluster_Delivery_Master");
    }

    public Model_Cluster_Delivery_Detail InventoryClusterDeliveryDetail() {
        return init(new Model_Cluster_Delivery_Detail(), "InventoryClusterDeliveryDetail", "Model_Cluster_Delivery_Detail", "Cluster_Delivery_Detail");
    }

    private <T extends Model> T init(T foModel, String fsName, String fsXML, String fsTable) {
        if (poGRider == null) {
            System.err.println("DeliveryIssuanceModels." + fsName + ": Application driver is not set.");
            return null;
        }
        foModel.setApplicationDriver(poGRider);
        foModel.setXML(fsXML);
        foModel.setTableName(fsTable);
        foModel.setLogWrapper(poLogWrapper);
        foModel.initialize();
        return foModel;
    }
}
