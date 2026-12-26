package ph.com.guanzongroup.cas.invx.whse.services;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import org.junit.Test;
import ph.com.guanzongroup.cas.invx.whse.StockRequest;

public class FactoriesTest {

    @Test
    public void withoutTheDriverNothingIsBuilt() {
        assertNull(new InvWarehouseModels(null).InventoryStockRequestMaster());
        assertNull(new InvWarehouseModels(null).InventoryStockRequestDetail());
        assertNull(new InvWarehouseControllers(null, null).StockRequest());
    }

    @Test
    public void eachCallGivesANewStockRequestOfTheUsersBranch() throws Exception {
        GRiderCAS loDriver = mock(GRiderCAS.class);
        when(loDriver.getBranchCode()).thenReturn("M001");
        InvWarehouseControllers loControllers = new InvWarehouseControllers(loDriver, null);
        StockRequest loFirst = loControllers.StockRequest();
        StockRequest loSecond = loControllers.StockRequest();
        assertNotSame(loFirst, loSecond);
        java.lang.reflect.Field loBranch = ph.com.guanzongroup.appdriver.agent.services.Transaction.class.getDeclaredField("psBranchCode");
        loBranch.setAccessible(true);
        assertEquals("M001", loBranch.get(loFirst));
    }

    @Test
    public void deliveryAndCountFactoriesWithoutTheDriver() {
        assertNull(new InvWarehouseModels(null).InventoryCountMaster());
        assertNull(new InvWarehouseModels(null).InventoryAdjustment());
        assertNull(new InvWarehouseControllers(null, null).InventoryCount());
        assertNull(new InvWarehouseControllers(null, null).InventoryAdjustment());
        assertNull(new InvWarehouseModels(null).InventoryAdjustmentMaster());
        assertNull(new InvWarehouseModels(null).InventoryAdjustmentDetail());
        assertNull(new InvWarehouseModels(null).InventoryAdjustmentSerial());
        DeliveryIssuanceControllers lo = new DeliveryIssuanceControllers(null, null);
        assertNull(lo.InventoryStockIssuance());
        assertNull(lo.InventoryStockIssuanceNeo());
        assertNull(lo.InventoryRequestApproval());
        assertNull(lo.DeliverySchedule());
        assertNull(new DeliveryIssuanceModels(null).InventoryTransferMaster());
    }

    @Test
    public void deliveryControllersAreNewOnEachCall() {
        GRiderCAS loDriver = mock(GRiderCAS.class);
        when(loDriver.getBranchCode()).thenReturn("M001");
        DeliveryIssuanceControllers lo = new DeliveryIssuanceControllers(loDriver, null);
        assertNotSame(lo.InventoryStockIssuance(), lo.InventoryStockIssuance());
        assertNotSame(lo.DeliverySchedule(), lo.DeliverySchedule());
        assertNotSame(new InvWarehouseControllers(loDriver, null).InventoryCount(), new InvWarehouseControllers(loDriver, null).InventoryCount());
        assertNotSame(new InvWarehouseControllers(loDriver, null).InventoryAdjustment(), new InvWarehouseControllers(loDriver, null).InventoryAdjustment());
    }

    @Test
    public void everyIndustryGetsTheSharedValidators() {
        for (String lsIndustry : new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "99"}) {
            assertEquals(ph.com.guanzongroup.cas.invx.whse.validators.DeliveryScheduleValidator.class,
                    ph.com.guanzongroup.cas.invx.whse.validators.DeliveryScheduleValidatorFactory.make(lsIndustry).getClass());
            assertEquals(ph.com.guanzongroup.cas.invx.whse.validators.InventoryCountValidator.class,
                    ph.com.guanzongroup.cas.invx.whse.validators.InventoryCountValidatorFactory.make(lsIndustry).getClass());
            assertEquals(ph.com.guanzongroup.cas.invx.whse.validators.InventoryStockIssuanceValidator.class,
                    ph.com.guanzongroup.cas.invx.whse.validators.InventoryIssuanceValidatorFactory.make(lsIndustry).getClass());
            assertEquals(ph.com.guanzongroup.cas.invx.whse.validators.InventoryClusterIssuanceValidator.class,
                    ph.com.guanzongroup.cas.invx.whse.validators.InventoryClusterIssuanceValidatorFactory.make(lsIndustry).getClass());
            assertEquals(ph.com.guanzongroup.cas.invx.whse.validators.InventoryStockRequestApprovalValidator.class,
                    ph.com.guanzongroup.cas.invx.whse.validators.InventoryStockRequestApprovalValidatorFactory.make(lsIndustry).getClass());
        }
    }
}
