package ph.com.guanzongroup.cas.invx.whse.ui;

/**
 * The industries' stock issuance screens (regular and Neo). integsys had the same copy for every industry (Appliance,
 * Car, Car_SP, LP_Food, MC, MC_SP, MP, Monarch_Food); it differed from the General screen only in what the
 * General one does temporarily: the industries' copies show the item's cost read only (Neo: and cap the issued
 * quantity at the quantity on hand). The History / Posting copies matched the General ones, so they open those.
 */
public final class WarehouseIndustryScreens {

    private WarehouseIndustryScreens() {
    }

    /** InventoryStockIssuanceNeoController + industry. */
    public static class StockIssuanceNeoIndustry extends InventoryStockIssuanceNeoController {

        public StockIssuanceNeoIndustry() {
            super(false);
        }
    }

    /** InventoryStockIssuanceNeoController_Approval + industry. */
    public static class StockIssuanceNeoApprovalIndustry extends InventoryStockIssuanceNeoController_Approval {

        public StockIssuanceNeoApprovalIndustry() {
            super(false);
        }
    }

    /** InventoryStockIssuanceController + industry: the item's cost, no cost entry. */
    public static class StockIssuanceIndustry extends InventoryStockIssuanceController {

        public StockIssuanceIndustry() {
            super(false);
        }
    }

    /** InventoryStockIssuanceConfirmationController + industry: the item's cost, no cost entry. */
    public static class StockIssuanceConfirmationIndustry extends InventoryStockIssuanceConfirmationController {

        public StockIssuanceConfirmationIndustry() {
            super(false);
        }
    }
}
