package ph.com.guanzongroup.cas.invx.whse.services;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.guanzon.appdriver.base.GRiderCAS;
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
        java.lang.reflect.Field loBranch = org.guanzon.appdriver.agent.services.Transaction.class.getDeclaredField("psBranchCode");
        loBranch.setAccessible(true);
        assertEquals("M001", loBranch.get(loFirst));
    }
}
