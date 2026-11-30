package ph.com.guanzongroup.cas.invx.whse.services;

import org.guanzon.appdriver.agent.services.Model;
import org.guanzon.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Stock_Request_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Stock_Request_Master;

/**
 * Creates the stock request models (same method names, metadata and tables as
 * cas-inv-warehouse's InvWarehouseModels; only the stock request part is
 * here). Each call gives a new model: cas-inv-warehouse kept one per factory.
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
