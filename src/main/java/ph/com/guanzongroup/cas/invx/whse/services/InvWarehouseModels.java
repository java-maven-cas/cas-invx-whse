package ph.com.guanzongroup.cas.invx.whse.services;

import ph.com.guanzongroup.appdriver.agent.services.Model;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Stock_Request_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Stock_Request_Master;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inventory_Adjustment;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Adjustment_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Adjustment_Master;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Adjustment_Serial;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inventory_Count_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inventory_Count_Master;

/**
 * Creates the stock request, inventory count and adjustment models (same
 * method names, metadata and tables as cas-inv-warehouse's InvWarehouseModels). Each call gives a new model: cas-inv-warehouse kept one per factory.
 */
public class InvWarehouseModels {

    private final GRiderCAS poGRider;

    public InvWarehouseModels(GRiderCAS applicationDriver) {
        poGRider = applicationDriver;
    }

    public Model_Inv_Stock_Request_Master InventoryStockRequestMaster() {
        return init(new Model_Inv_Stock_Request_Master(), "InventoryStockRequestMaster",
                "Model_Inv_Stock_Request_Master", "Inv_Stock_Request_Master");
    }

    public Model_Inv_Stock_Request_Detail InventoryStockRequestDetail() {
        return init(new Model_Inv_Stock_Request_Detail(), "InventoryStockRequestDetail",
                "Model_Inv_Stock_Request_Detail", "Inv_Stock_Request_Detail");
    }

    public Model_Inventory_Count_Master InventoryCountMaster() {
        return init(new Model_Inventory_Count_Master(), "InventoryCountMaster",
                "Model_Inventory_Count_Master", "Inventory_Count_Master");
    }

    public Model_Inventory_Count_Detail InventoryCountDetail() {
        return init(new Model_Inventory_Count_Detail(), "InventoryCountDetail",
                "Model_Inventory_Count_Detail", "Inventory_Count_Detail");
    }

    public Model_Inventory_Adjustment InventoryAdjustment() {
        return init(new Model_Inventory_Adjustment(), "InventoryAdjustment",
                "Model_Inventory_Adjustment", "Inventory_Adjustment");
    }

    public Model_Inv_Adjustment_Master InventoryAdjustmentMaster() {
        return init(new Model_Inv_Adjustment_Master(), "InventoryAdjustmentMaster",
                "Model_Inv_Adjustment_Master", "Inv_Adjustment_Master");
    }

    public Model_Inv_Adjustment_Detail InventoryAdjustmentDetail() {
        return init(new Model_Inv_Adjustment_Detail(), "InventoryAdjustmentDetail",
                "Model_Inv_Adjustment_Detail", "Inv_Adjustment_Detail");
    }

    public Model_Inv_Adjustment_Serial InventoryAdjustmentSerial() {
        return init(new Model_Inv_Adjustment_Serial(), "InventoryAdjustmentSerial",
                "Model_Inv_Adjustment_Serial", "Inv_Adjustment_Serial");
    }

    private <T extends Model> T init(T foModel, String fsName, String fsXML, String fsTable) {
        if (poGRider == null) {
            System.err.println("InvWarehouseModels." + fsName + ": Application driver is not set.");
            return null;
        }
        foModel.setApplicationDriver(poGRider);
        foModel.setXML(fsXML);
        foModel.setTableName(fsTable);
        foModel.initialize();
        return foModel;
    }
}
