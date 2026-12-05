package ph.com.guanzongroup.cas.invx.whse.validators;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.constant.UserRight;
import ph.com.guanzongroup.appdriver.iface.GValidator;
import org.json.simple.JSONObject;
import org.junit.Before;
import org.junit.Test;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Stock_Request_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Stock_Request_Master;
import ph.com.guanzongroup.cas.invx.whse.status.StockRequestStatus;

public class StockRequestValidatorTest {

    private GRiderCAS driver;
    private Model_Inv_Stock_Request_Master master;
    private ArrayList<Object> details;

    @Before
    public void request() throws Exception {
        driver = mock(GRiderCAS.class);
        when(driver.getServerDate()).thenReturn(new Timestamp(System.currentTimeMillis()));
        when(driver.getUserLevel()).thenReturn(UserRight.ENCODER);
        master = mock(Model_Inv_Stock_Request_Master.class);
        when(master.getTransactionDate()).thenReturn(new Date());
        when(master.getBranchCode()).thenReturn("M001");
        when(master.getIndustryId()).thenReturn("01");
        when(master.getCompanyID()).thenReturn("C001");
        details = new ArrayList<>();
        details.add(line("S0001"));
        details.add(line(""));
    }

    private static Model_Inv_Stock_Request_Detail line(String fsStock) {
        Model_Inv_Stock_Request_Detail loLine = mock(Model_Inv_Stock_Request_Detail.class);
        when(loLine.getStockId()).thenReturn(fsStock);
        return loLine;
    }

    private JSONObject validate(GValidator foValidator, String fsStatus) {
        foValidator.setApplicationDriver(driver);
        foValidator.setTransactionStatus(fsStatus);
        foValidator.setMaster(master);
        foValidator.setDetail(details);
        return foValidator.validate();
    }

    @Test
    public void aCompleteNewRequestPasses() {
        JSONObject loJSON = validate(new StockRequestValidator(true), StockRequestStatus.OPEN);
        assertEquals("success", loJSON.get("result"));
        assertEquals(false, loJSON.get("isRequiredApproval"));
    }

    @Test
    public void aNewRequestNeedsDateBranchAndAnItem() {
        when(master.getBranchCode()).thenReturn("");
        assertEquals("Branch is not set.", validate(new StockRequestValidator(true), StockRequestStatus.OPEN).get("message"));

        when(master.getBranchCode()).thenReturn("M001");
        details.clear();
        details.add(line(null));
        assertEquals("Detail is not set.", validate(new StockRequestValidator(true), StockRequestStatus.OPEN).get("message"));

        when(master.getTransactionDate()).thenReturn(null);
        assertEquals("Invalid Transaction Date.", validate(new StockRequestValidator(true), StockRequestStatus.OPEN).get("message"));
    }

    @Test
    public void confirmingNeedsTheCompany() {
        when(master.getCompanyID()).thenReturn("");
        JSONObject loJSON = validate(new StockRequestValidator(false), StockRequestStatus.CONFIRMED);
        assertEquals("error", loJSON.get("result"));
        assertEquals("Company is not set.", loJSON.get("message"));
    }

    @Test
    public void voidingByAnEncoderNeedsApprovalExceptForGeneral() {
        assertEquals(true, validate(new StockRequestValidator(true), StockRequestStatus.VOID).get("isRequiredApproval"));
        assertEquals(false, validate(new StockRequestValidator(false), StockRequestStatus.VOID).get("isRequiredApproval"));

        when(driver.getUserLevel()).thenReturn(UserRight.SYSADMIN);
        assertEquals(false, validate(new StockRequestValidator(true), StockRequestStatus.VOID).get("isRequiredApproval"));
    }

    @Test
    public void theFactoryKeepsTheIndustries() {
        for (String lsIndustry : new String[]{"00", "01", "02", "03", "04"}) {
            assertTrue(lsIndustry, ((StockRequestValidator) StockRequestValidatorFactory.make(lsIndustry)).isVoidApprovalRequired());
        }
        assertFalse(((StockRequestValidator) StockRequestValidatorFactory.make("05")).isVoidApprovalRequired());
        assertFalse(((StockRequestValidator) StockRequestValidatorFactory.make("")).isVoidApprovalRequired());
    }
}
