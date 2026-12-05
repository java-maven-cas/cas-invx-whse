package ph.com.guanzongroup.cas.invx.whse.ui;

import java.util.ServiceLoader;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenEntry;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenProvider;
import org.junit.Test;

import static org.junit.Assert.*;

public class WarehouseScreensTest {

    @Test
    public void providerIsRegistered() {
        boolean found = false;
        for (ScreenProvider provider : ServiceLoader.load(ScreenProvider.class)) {
            found |= provider instanceof WarehouseScreens;
        }
        assertTrue(found);
    }

    @Test
    public void everyScreenHasItsFxml() {
        WarehouseScreens screens = new WarehouseScreens();
        assertEquals("cas-invx-whse", screens.getModule());
        assertEquals(53, screens.getScreens().size()); //19 + Neo (5) + industry stock request / ROQ (24) + stock issuance (2) + inventory adjustment (3)
        for (ScreenEntry entry : screens.getScreens()) {
            assertNotNull(entry.getFxml(), WarehouseScreens.class.getResource(entry.getFxml()));
            assertTrue(entry.getKeys().toString(), entry.getKeys().stream().anyMatch(k -> k.startsWith("ph.com.guanzongroup.integsys.views.")));
        }
    }

    @Test
    public void stylesArePackaged() {
        assertNotNull(WarehouseScreens.class.getResource("/ph/com/guanzongroup/cas/invx/whse/css/StyleSheet.css"));
        assertNotNull(WarehouseScreens.class.getResource("/ph/com/guanzongroup/cas/invx/whse/css/Tables.css"));
    }

    @Test
    public void actionsMatchWhatTheScreensHide() throws Exception {
        //the keys declared for user access are the ones each screen passes to ScreenAccess
        java.io.File loDir = new java.io.File(System.getProperty("whse.src", "src/main/java"), "ph/com/guanzongroup/cas/invx/whse/ui");
        org.junit.Assume.assumeTrue("sources not found from " + new java.io.File(".").getAbsolutePath(), loDir.isDirectory());
        for (ScreenEntry entry : new WarehouseScreens().getScreens()) {
            //an industry screen (a nested class) is its General screen with a flag: read the General one's source
            Class<?> loClass = entry.getControllerClass().getEnclosingClass() == null
                    ? entry.getControllerClass() : entry.getControllerClass().getSuperclass();
            String lsSource = new String(java.nio.file.Files.readAllBytes(
                    new java.io.File(loDir, loClass.getSimpleName() + ".java").toPath()), "UTF-8");
            java.util.Set<String> laDeclared = new java.util.TreeSet<>();
            for (ph.com.guanzongroup.appdriver.agent.screen.ScreenAction action : entry.getActions()) {
                laDeclared.add(action.getKey());
            }
            java.util.Set<String> laUsed = new java.util.TreeSet<>();
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("\\.action\\(\"([A-Z]+)\"").matcher(lsSource);
            while (m.find()) {
                laUsed.add(m.group(1));
            }
            assertEquals(entry.getControllerClass().getSimpleName(), laDeclared, laUsed);
        }
    }

    @Test
    public void popUpsArePackaged() {
        for (String lsFxml : new String[]{"AttachmentDialog"}) {
            assertNotNull(lsFxml, WarehouseScreens.class.getResource("/ph/com/guanzongroup/cas/invx/whse/ui/" + lsFxml + ".fxml"));
        }
    }

    @Test
    public void neoStockIssuanceOpensForEveryIndustry() throws Exception {
        java.util.Map<String, ScreenEntry> laKeys = new java.util.HashMap<>();
        for (ScreenEntry entry : new WarehouseScreens().getScreens()) {
            for (String lsKey : entry.getKeys()) {
                assertNull("key twice: " + lsKey, laKeys.put(lsKey, entry));
            }
        }
        for (String lsScreen : new String[]{"InventoryStockIssuanceNeoController", "InventoryStockIssuanceNeoController_Approval",
            "InventoryStockIssuanceNeoController_History"}) {
            for (String lsIndustry : new String[]{"", "Appliance", "Car", "Car_SP", "LP_Food", "MC", "MC_SP", "MP", "Monarch_Food"}) {
                assertNotNull(lsScreen + lsIndustry, laKeys.get("ph.com.guanzongroup.integsys.views." + lsScreen + lsIndustry));
            }
        }
        //General: temporary cost entry; industries: the item's cost and the issued-quantity cap
        java.lang.reflect.Field loField = InventoryStockIssuanceNeoController.class.getDeclaredField("pbTemporaryCost");
        loField.setAccessible(true);
        assertTrue((Boolean) loField.get(new InventoryStockIssuanceNeoController()));
        assertFalse((Boolean) loField.get(new WarehouseIndustryScreens.StockIssuanceNeoIndustry()));
        loField = InventoryStockIssuanceNeoController_Approval.class.getDeclaredField("pbTemporaryCost");
        loField.setAccessible(true);
        assertFalse((Boolean) loField.get(new WarehouseIndustryScreens.StockIssuanceNeoApprovalIndustry()));
    }

    @Test
    public void everyIndustryWarehouseMenuObjectOpensOneScreen() {
        java.util.Map<String, ScreenEntry> laKeys = new java.util.HashMap<>();
        for (ScreenEntry entry : new WarehouseScreens().getScreens()) {
            for (String lsKey : entry.getKeys()) {
                assertNull("key twice: " + lsKey, laKeys.put(lsKey, entry));
            }
        }
        String[] laIndustries = {"Car", "Car_SP", "LP_Food", "MC", "MC_SP", "MP", "Monarch_Food"};
        for (String lsScreen : new String[]{"DeliverySchedule_EntryController", "DeliverySchedule_ConfirmationController",
            "DeliverySchedule_HistoryController", "InventoryStockIssuanceController", "InventoryStockIssuanceConfirmationController",
            "InventoryStockIssuance_PostingController", "InventoryStockIssuanceHistoryController", "InventoryRequest_ApprovalController"}) {
            for (String lsIndustry : laIndustries) {
                assertNotNull(lsScreen + lsIndustry, laKeys.get("ph.com.guanzongroup.integsys.views." + lsScreen + lsIndustry));
            }
            assertNotNull(lsScreen + "Appliance", laKeys.get("ph.com.guanzongroup.integsys.views." + lsScreen + "Appliance"));
        }
        for (String lsScreen : new String[]{"InvRequest_EntryController", "InvRequest_ConfirmationController", "InvRequest_HistoryController",
            "InvRequest_Roq_EntryController", "InvRequest_Roq_ConfirmationController", "InvRequest_Roq_HistoryController"}) {
            for (String lsIndustry : laIndustries) {
                assertNotNull(lsScreen + lsIndustry, laKeys.get("ph.com.guanzongroup.integsys.views." + lsScreen + lsIndustry));
            }
            assertNotNull(lsScreen + "Appliances", laKeys.get("ph.com.guanzongroup.integsys.views." + lsScreen + "Appliances"));
        }
    }
}
