package ph.com.guanzongroup.cas.invx.whse.ui;

import java.util.ArrayList;
import java.util.List;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenAction;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenEntry;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenProvider;

/**
 * The warehouse screens cas-app opens, by the integsys menu objects
 * (xxxSysMenuOthers.sObjectNm) of the screens they replace (General): stock
 * request (and the ROQ request), request approval, stock issuance, delivery
 * schedule, inventory count and its report, inventory adjustment. Some FXML keep integsys' names
 * (InvRequest_ROQ_*, InventoryStockIssuancePosting, InventoryStockIssuance_Confirmation
 * / _History).
 */
public class WarehouseScreens implements ScreenProvider {

    private static final String INTEGSYS = "ph.com.guanzongroup.integsys.views.";
    private static final String FXML = "/ph/com/guanzongroup/cas/invx/whse/ui/";

    //the buttons user access can allow or deny; each screen hides the denied ones with
    //ScreenAccess in initialize(). Keep the keys the same in both places.
    static final ScreenAction NEW = ScreenAction.of("NEW", "New");
    static final ScreenAction UPDATE = ScreenAction.of("UPDATE", "Update");
    static final ScreenAction CONFIRM = ScreenAction.of("CONFIRM", "Confirm");
    static final ScreenAction APPROVE = ScreenAction.of("APPROVE", "Approve");
    static final ScreenAction VERIFY = ScreenAction.of("VERIFY", "Verify");
    static final ScreenAction VOID = ScreenAction.of("VOID", "Void");
    static final ScreenAction POST = ScreenAction.of("POST", "Post");
    static final ScreenAction PRINT = ScreenAction.of("PRINT", "Print");
    static final ScreenAction ATTACH = ScreenAction.of("ATTACH", "Add / remove attachments");
    static final ScreenAction DEPARTURE = ScreenAction.of("DEPARTURE", "Departure");
    static final ScreenAction ARRIVAL = ScreenAction.of("ARRIVAL", "Arrival");

    @Override
    public String getModule() {
        return "cas-invx-whse";
    }

    @Override
    public List<ScreenEntry> getScreens() {
        List<ScreenEntry> laScreens = new ArrayList<>();
        //stock request, and the ROQ (reorder quantity) request
        laScreens.add(ScreenEntry.of(InvRequest_EntryController.class,
                FXML + "InvRequest_Entry.fxml", INTEGSYS + "InvRequest_EntryController")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_ConfirmationController.class,
                FXML + "InvRequest_Confirmation.fxml", INTEGSYS + "InvRequest_ConfirmationController")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_HistoryController.class,
                FXML + "InvRequest_History.fxml", INTEGSYS + "InvRequest_HistoryController"));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_EntryController.class,
                FXML + "InvRequest_ROQ_Entry.fxml", INTEGSYS + "InvRequest_Roq_EntryController")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_ConfirmationController.class,
                FXML + "InvRequest_ROQ_Confirmation.fxml", INTEGSYS + "InvRequest_Roq_ConfirmationController")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_HistoryController.class,
                FXML + "InvRequest_ROQ_History.fxml", INTEGSYS + "InvRequest_Roq_HistoryController"));
        laScreens.add(ScreenEntry.of(InventoryRequest_ApprovalController.class,
                FXML + "InventoryRequest_Approval.fxml", INTEGSYS + "InventoryRequest_ApprovalController",
                INTEGSYS + "InventoryRequest_ApprovalControllerAppliance", INTEGSYS + "InventoryRequest_ApprovalControllerCar", INTEGSYS + "InventoryRequest_ApprovalControllerCar_SP", INTEGSYS + "InventoryRequest_ApprovalControllerLP_Food", INTEGSYS + "InventoryRequest_ApprovalControllerMC", INTEGSYS + "InventoryRequest_ApprovalControllerMC_SP", INTEGSYS + "InventoryRequest_ApprovalControllerMP", INTEGSYS + "InventoryRequest_ApprovalControllerMonarch_Food")
                .withActions(UPDATE));
        //stock issuance (delivery to branches) and its schedule
        laScreens.add(ScreenEntry.of(InventoryStockIssuanceController.class,
                FXML + "InventoryStockIssuance.fxml", INTEGSYS + "InventoryStockIssuanceController")
                .withActions(NEW, UPDATE, VOID, PRINT));
        laScreens.add(ScreenEntry.of(InventoryStockIssuanceConfirmationController.class,
                FXML + "InventoryStockIssuance_Confirmation.fxml", INTEGSYS + "InventoryStockIssuanceConfirmationController")
                .withActions(UPDATE, APPROVE, DEPARTURE, VOID, PRINT));
        laScreens.add(ScreenEntry.of(InventoryStockIssuance_PostingController.class,
                FXML + "InventoryStockIssuancePosting.fxml", INTEGSYS + "InventoryStockIssuance_PostingController",
                INTEGSYS + "InventoryStockIssuance_PostingControllerAppliance", INTEGSYS + "InventoryStockIssuance_PostingControllerCar", INTEGSYS + "InventoryStockIssuance_PostingControllerCar_SP", INTEGSYS + "InventoryStockIssuance_PostingControllerLP_Food", INTEGSYS + "InventoryStockIssuance_PostingControllerMC", INTEGSYS + "InventoryStockIssuance_PostingControllerMC_SP", INTEGSYS + "InventoryStockIssuance_PostingControllerMP", INTEGSYS + "InventoryStockIssuance_PostingControllerMonarch_Food")
                .withActions(POST));
        laScreens.add(ScreenEntry.of(InventoryStockIssuanceHistoryController.class,
                FXML + "InventoryStockIssuance_History.fxml", INTEGSYS + "InventoryStockIssuanceHistoryController",
                INTEGSYS + "InventoryStockIssuanceHistoryControllerAppliance", INTEGSYS + "InventoryStockIssuanceHistoryControllerCar", INTEGSYS + "InventoryStockIssuanceHistoryControllerCar_SP", INTEGSYS + "InventoryStockIssuanceHistoryControllerLP_Food", INTEGSYS + "InventoryStockIssuanceHistoryControllerMC", INTEGSYS + "InventoryStockIssuanceHistoryControllerMC_SP", INTEGSYS + "InventoryStockIssuanceHistoryControllerMP", INTEGSYS + "InventoryStockIssuanceHistoryControllerMonarch_Food")
                .withActions(ARRIVAL, PRINT));
        laScreens.add(ScreenEntry.of(DeliverySchedule_EntryController.class,
                FXML + "DeliverySchedule_Entry.fxml", INTEGSYS + "DeliverySchedule_EntryController",
                INTEGSYS + "DeliverySchedule_EntryControllerAppliance", INTEGSYS + "DeliverySchedule_EntryControllerCar", INTEGSYS + "DeliverySchedule_EntryControllerCar_SP", INTEGSYS + "DeliverySchedule_EntryControllerLP_Food", INTEGSYS + "DeliverySchedule_EntryControllerMC", INTEGSYS + "DeliverySchedule_EntryControllerMC_SP", INTEGSYS + "DeliverySchedule_EntryControllerMP", INTEGSYS + "DeliverySchedule_EntryControllerMonarch_Food")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(DeliverySchedule_ConfirmationController.class,
                FXML + "DeliverySchedule_Confirmation.fxml", INTEGSYS + "DeliverySchedule_ConfirmationController",
                INTEGSYS + "DeliverySchedule_ConfirmationControllerAppliance", INTEGSYS + "DeliverySchedule_ConfirmationControllerCar", INTEGSYS + "DeliverySchedule_ConfirmationControllerCar_SP", INTEGSYS + "DeliverySchedule_ConfirmationControllerLP_Food", INTEGSYS + "DeliverySchedule_ConfirmationControllerMC", INTEGSYS + "DeliverySchedule_ConfirmationControllerMC_SP", INTEGSYS + "DeliverySchedule_ConfirmationControllerMP", INTEGSYS + "DeliverySchedule_ConfirmationControllerMonarch_Food")
                .withActions(UPDATE, APPROVE, VOID));
        laScreens.add(ScreenEntry.of(DeliverySchedule_HistoryController.class,
                FXML + "DeliverySchedule_History.fxml", INTEGSYS + "DeliverySchedule_HistoryController",
                INTEGSYS + "DeliverySchedule_HistoryControllerAppliance", INTEGSYS + "DeliverySchedule_HistoryControllerCar", INTEGSYS + "DeliverySchedule_HistoryControllerCar_SP", INTEGSYS + "DeliverySchedule_HistoryControllerLP_Food", INTEGSYS + "DeliverySchedule_HistoryControllerMC", INTEGSYS + "DeliverySchedule_HistoryControllerMC_SP", INTEGSYS + "DeliverySchedule_HistoryControllerMP", INTEGSYS + "DeliverySchedule_HistoryControllerMonarch_Food")
                .withActions(POST));
        //inventory count
        laScreens.add(ScreenEntry.of(InventoryCountController.class,
                FXML + "InventoryCount.fxml", INTEGSYS + "InventoryCountController")
                .withActions(NEW, UPDATE, VOID, ATTACH));
        laScreens.add(ScreenEntry.of(InventoryCount_ConfirmationController.class,
                FXML + "InventoryCount_Confirmation.fxml", INTEGSYS + "InventoryCount_ConfirmationController")
                .withActions(UPDATE, VERIFY, VOID, ATTACH));
        laScreens.add(ScreenEntry.of(InventoryCount_PostingController.class,
                FXML + "InventoryCount_Posting.fxml", INTEGSYS + "InventoryCount_PostingController")
                .withActions(POST, ATTACH));
        laScreens.add(ScreenEntry.of(InventoryCount_HistoryController.class,
                FXML + "InventoryCount_History.fxml", INTEGSYS + "InventoryCount_HistoryController")
                .withActions(ATTACH));
        laScreens.add(ScreenEntry.of(InventoryCountReportController.class,
                FXML + "InventoryCountReport.fxml", INTEGSYS + "InventoryCountReportController"));
        //inventory adjustment (cas-inv's InvAdjustment, integsys 2026-12-05); the Serial window opens from Entry
        laScreens.add(ScreenEntry.of(InventoryAdjustment_EntryController.class,
                FXML + "InventoryAdjustment_Entry.fxml", INTEGSYS + "InventoryAdjustment_EntryController")
                .withActions(NEW, UPDATE, CONFIRM, VOID, ATTACH));
        laScreens.add(ScreenEntry.of(InventoryAdjustment_HistoryController.class,
                FXML + "InventoryAdjustment_History.fxml", INTEGSYS + "InventoryAdjustment_HistoryController"));
        laScreens.add(ScreenEntry.of(InventoryAdjustment_ReportController.class,
                FXML + "InventoryAdjustment_Report.fxml", INTEGSYS + "InventoryAdjustment_ReportController")
                .withActions(PRINT));
        //the industries' stock request / ROQ copies (integsys InvRequest_EntryControllerCar, ...): separate forks,
        //one screen per pair that was the same screen (SP Car + SP MC, LP + Monarch Food, Appliances + MP, Car + MC)
        laScreens.add(ScreenEntry.of(InvRequest_EntryControllerCar_SP.class,
                FXML + "InvRequest_EntryCar_SP.fxml", INTEGSYS + "InvRequest_EntryControllerCar_SP", INTEGSYS + "InvRequest_EntryControllerMC_SP")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_EntryControllerLP_Food.class,
                FXML + "InvRequest_EntryLP_Food.fxml", INTEGSYS + "InvRequest_EntryControllerLP_Food", INTEGSYS + "InvRequest_EntryControllerMonarch_Food")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_EntryControllerAppliances.class,
                FXML + "InvRequest_EntryAppliances.fxml", INTEGSYS + "InvRequest_EntryControllerAppliances", INTEGSYS + "InvRequest_EntryControllerMP")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_EntryControllerCar.class,
                FXML + "InvRequest_EntryCar.fxml", INTEGSYS + "InvRequest_EntryControllerCar", INTEGSYS + "InvRequest_EntryControllerMC")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_ConfirmationControllerCar_SP.class,
                FXML + "InvRequest_ConfirmationCar_SP.fxml", INTEGSYS + "InvRequest_ConfirmationControllerCar_SP", INTEGSYS + "InvRequest_ConfirmationControllerMC_SP")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_ConfirmationControllerLP_Food.class,
                FXML + "InvRequest_ConfirmationLP_Food.fxml", INTEGSYS + "InvRequest_ConfirmationControllerLP_Food", INTEGSYS + "InvRequest_ConfirmationControllerMonarch_Food")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_ConfirmationControllerAppliances.class,
                FXML + "InvRequest_ConfirmationAppliances.fxml", INTEGSYS + "InvRequest_ConfirmationControllerAppliances", INTEGSYS + "InvRequest_ConfirmationControllerMP")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_ConfirmationControllerCar.class,
                FXML + "InvRequest_ConfirmationCar.fxml", INTEGSYS + "InvRequest_ConfirmationControllerCar", INTEGSYS + "InvRequest_ConfirmationControllerMC")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_HistoryControllerCar_SP.class,
                FXML + "InvRequest_HistoryCar_SP.fxml", INTEGSYS + "InvRequest_HistoryControllerCar_SP", INTEGSYS + "InvRequest_HistoryControllerMC_SP"));
        laScreens.add(ScreenEntry.of(InvRequest_HistoryControllerLP_Food.class,
                FXML + "InvRequest_HistoryLP_Food.fxml", INTEGSYS + "InvRequest_HistoryControllerLP_Food", INTEGSYS + "InvRequest_HistoryControllerMonarch_Food"));
        laScreens.add(ScreenEntry.of(InvRequest_HistoryControllerAppliances.class,
                FXML + "InvRequest_HistoryAppliances.fxml", INTEGSYS + "InvRequest_HistoryControllerAppliances", INTEGSYS + "InvRequest_HistoryControllerMP"));
        laScreens.add(ScreenEntry.of(InvRequest_HistoryControllerCar.class,
                FXML + "InvRequest_HistoryCar.fxml", INTEGSYS + "InvRequest_HistoryControllerCar", INTEGSYS + "InvRequest_HistoryControllerMC"));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_EntryControllerCar_SP.class,
                FXML + "InvRequest_Roq_EntryCar_SP.fxml", INTEGSYS + "InvRequest_Roq_EntryControllerCar_SP", INTEGSYS + "InvRequest_Roq_EntryControllerMC_SP")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_EntryControllerMonarch_Food.class,
                FXML + "InvRequest_Roq_EntryMonarch_Food.fxml", INTEGSYS + "InvRequest_Roq_EntryControllerLP_Food", INTEGSYS + "InvRequest_Roq_EntryControllerMonarch_Food")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_EntryControllerAppliances.class,
                FXML + "InvRequest_Roq_EntryAppliances.fxml", INTEGSYS + "InvRequest_Roq_EntryControllerAppliances", INTEGSYS + "InvRequest_Roq_EntryControllerMP")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_EntryControllerMC.class,
                FXML + "InvRequest_Roq_EntryMC.fxml", INTEGSYS + "InvRequest_Roq_EntryControllerCar", INTEGSYS + "InvRequest_Roq_EntryControllerMC")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_ConfirmationControllerCar_SP.class,
                FXML + "InvRequest_Roq_ConfirmationCar_SP.fxml", INTEGSYS + "InvRequest_Roq_ConfirmationControllerCar_SP", INTEGSYS + "InvRequest_Roq_ConfirmationControllerMC_SP")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_ConfirmationControllerMonarch_Food.class,
                FXML + "InvRequest_Roq_ConfirmationMonarch_Food.fxml", INTEGSYS + "InvRequest_Roq_ConfirmationControllerLP_Food", INTEGSYS + "InvRequest_Roq_ConfirmationControllerMonarch_Food")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_ConfirmationControllerAppliances.class,
                FXML + "InvRequest_Roq_ConfirmationAppliances.fxml", INTEGSYS + "InvRequest_Roq_ConfirmationControllerAppliances", INTEGSYS + "InvRequest_Roq_ConfirmationControllerMP")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_ConfirmationControllerMC.class,
                FXML + "InvRequest_Roq_ConfirmationMC.fxml", INTEGSYS + "InvRequest_Roq_ConfirmationControllerCar", INTEGSYS + "InvRequest_Roq_ConfirmationControllerMC")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_HistoryControllerMC_SP.class,
                FXML + "InvRequest_Roq_HistoryMC_SP.fxml", INTEGSYS + "InvRequest_Roq_HistoryControllerCar_SP", INTEGSYS + "InvRequest_Roq_HistoryControllerMC_SP"));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_HistoryControllerLP_Food.class,
                FXML + "InvRequest_Roq_HistoryLP_Food.fxml", INTEGSYS + "InvRequest_Roq_HistoryControllerLP_Food", INTEGSYS + "InvRequest_Roq_HistoryControllerMonarch_Food"));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_HistoryControllerAppliances.class,
                FXML + "InvRequest_Roq_HistoryAppliances.fxml", INTEGSYS + "InvRequest_Roq_HistoryControllerAppliances", INTEGSYS + "InvRequest_Roq_HistoryControllerMP"));
        laScreens.add(ScreenEntry.of(InvRequest_Roq_HistoryControllerCar.class,
                FXML + "InvRequest_Roq_HistoryCar.fxml", INTEGSYS + "InvRequest_Roq_HistoryControllerCar", INTEGSYS + "InvRequest_Roq_HistoryControllerMC"));
        //the industries' stock issuance and confirmation: the item's cost, no cost entry (WarehouseIndustryScreens)
        laScreens.add(ScreenEntry.of(WarehouseIndustryScreens.StockIssuanceIndustry.class,
                FXML + "InventoryStockIssuance.fxml", INTEGSYS + "InventoryStockIssuanceControllerAppliance", INTEGSYS + "InventoryStockIssuanceControllerCar", INTEGSYS + "InventoryStockIssuanceControllerCar_SP", INTEGSYS + "InventoryStockIssuanceControllerLP_Food", INTEGSYS + "InventoryStockIssuanceControllerMC", INTEGSYS + "InventoryStockIssuanceControllerMC_SP", INTEGSYS + "InventoryStockIssuanceControllerMP", INTEGSYS + "InventoryStockIssuanceControllerMonarch_Food")
                .withActions(NEW, UPDATE, VOID, PRINT));
        laScreens.add(ScreenEntry.of(WarehouseIndustryScreens.StockIssuanceConfirmationIndustry.class,
                FXML + "InventoryStockIssuance_Confirmation.fxml", INTEGSYS + "InventoryStockIssuanceConfirmationControllerAppliance", INTEGSYS + "InventoryStockIssuanceConfirmationControllerCar", INTEGSYS + "InventoryStockIssuanceConfirmationControllerCar_SP", INTEGSYS + "InventoryStockIssuanceConfirmationControllerLP_Food", INTEGSYS + "InventoryStockIssuanceConfirmationControllerMC", INTEGSYS + "InventoryStockIssuanceConfirmationControllerMC_SP", INTEGSYS + "InventoryStockIssuanceConfirmationControllerMP", INTEGSYS + "InventoryStockIssuanceConfirmationControllerMonarch_Food")
                .withActions(UPDATE, APPROVE, DEPARTURE, VOID, PRINT));
        //Neo stock issuance (General); the industries' integsys copies (InventoryStockIssuanceNeoControllerMC, ...)
        //keep the item's cost read only and cap the issued quantity (WarehouseIndustryScreens)
        laScreens.add(ScreenEntry.of(InventoryStockIssuanceNeoController.class,
                FXML + "InventoryStockIssuanceNeo.fxml", INTEGSYS + "InventoryStockIssuanceNeoController")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(WarehouseIndustryScreens.StockIssuanceNeoIndustry.class,
                FXML + "InventoryStockIssuanceNeo.fxml", INTEGSYS + "InventoryStockIssuanceNeoControllerAppliance", INTEGSYS + "InventoryStockIssuanceNeoControllerCar", INTEGSYS + "InventoryStockIssuanceNeoControllerCar_SP", INTEGSYS + "InventoryStockIssuanceNeoControllerLP_Food", INTEGSYS + "InventoryStockIssuanceNeoControllerMC", INTEGSYS + "InventoryStockIssuanceNeoControllerMC_SP", INTEGSYS + "InventoryStockIssuanceNeoControllerMP", INTEGSYS + "InventoryStockIssuanceNeoControllerMonarch_Food")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(ScreenEntry.of(InventoryStockIssuanceNeoController_Approval.class,
                FXML + "InventoryStockIssuanceNeo_Approval.fxml", INTEGSYS + "InventoryStockIssuanceNeoController_Approval")
                .withActions(UPDATE, APPROVE, VOID, PRINT));
        laScreens.add(ScreenEntry.of(WarehouseIndustryScreens.StockIssuanceNeoApprovalIndustry.class,
                FXML + "InventoryStockIssuanceNeo_Approval.fxml", INTEGSYS + "InventoryStockIssuanceNeoController_ApprovalAppliance", INTEGSYS + "InventoryStockIssuanceNeoController_ApprovalCar", INTEGSYS + "InventoryStockIssuanceNeoController_ApprovalCar_SP", INTEGSYS + "InventoryStockIssuanceNeoController_ApprovalLP_Food", INTEGSYS + "InventoryStockIssuanceNeoController_ApprovalMC", INTEGSYS + "InventoryStockIssuanceNeoController_ApprovalMC_SP", INTEGSYS + "InventoryStockIssuanceNeoController_ApprovalMP", INTEGSYS + "InventoryStockIssuanceNeoController_ApprovalMonarch_Food")
                .withActions(UPDATE, APPROVE, VOID, PRINT));
        laScreens.add(ScreenEntry.of(InventoryStockIssuanceNeoController_History.class,
                FXML + "InventoryStockIssuanceNeo_History.fxml", INTEGSYS + "InventoryStockIssuanceNeoController_History",
                INTEGSYS + "InventoryStockIssuanceNeoController_HistoryAppliance", INTEGSYS + "InventoryStockIssuanceNeoController_HistoryCar", INTEGSYS + "InventoryStockIssuanceNeoController_HistoryCar_SP", INTEGSYS + "InventoryStockIssuanceNeoController_HistoryLP_Food", INTEGSYS + "InventoryStockIssuanceNeoController_HistoryMC", INTEGSYS + "InventoryStockIssuanceNeoController_HistoryMC_SP", INTEGSYS + "InventoryStockIssuanceNeoController_HistoryMP", INTEGSYS + "InventoryStockIssuanceNeoController_HistoryMonarch_Food")
                .withActions(PRINT));
        return laScreens;
    }
}
