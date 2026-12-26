package ph.com.guanzongroup.cas.invx.whse.validators;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.constant.UserRight;
import ph.com.guanzongroup.appdriver.iface.GValidator;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Stock_Request_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inv_Stock_Request_Master;
import ph.com.guanzongroup.cas.invx.whse.status.StockRequestStatus;
import org.json.simple.JSONObject;

/**
 * Checks a stock request before it is saved or its status changes. Replaces
 * cas-inv-warehouse's StockRequest_MP / _MC / _Vehicle / _Hospitality / _LP /
 * _General (and the unused _Appliances / _SP): they were the same code, except
 * that _General never asks approval to void a request saved by an encoder.
 *
 * <p>Kept as it was: the "change of transaction date" check can never be true
 * (a date after and before the server date at once), so it never asks
 * approval.</p>
 */
public class StockRequestValidator implements GValidator {

    private final boolean pbVoidNeedsApproval;

    /**
     * @param voidNeedsApproval true when voiding by a user at encoder level or
     * lower needs approval (all industries but General)
     */
    public StockRequestValidator(boolean voidNeedsApproval) {
        pbVoidNeedsApproval = voidNeedsApproval;
    }

    /** True when voiding by an encoder needs approval. */
    public boolean isVoidApprovalRequired() {
        return pbVoidNeedsApproval;
    }

    GRiderCAS poGrider;
    String psTranStat;
    JSONObject poJSON;

    Model_Inv_Stock_Request_Master poMaster;
    ArrayList<Model_Inv_Stock_Request_Detail> poDetail;

    @Override
    public void setApplicationDriver(Object applicationDriver) {
        poGrider = (GRiderCAS) applicationDriver;
    }

    @Override
    public void setTransactionStatus(String transactionStatus) {
        psTranStat = transactionStatus;
    }

    @Override
    public void setMaster(Object value) {
        poMaster = (Model_Inv_Stock_Request_Master) value;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void setDetail(ArrayList<Object> value) {
        poDetail = (ArrayList<Model_Inv_Stock_Request_Detail>) (ArrayList<?>) value;
    }

    @Override
    public void setOthers(ArrayList<Object> value) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public JSONObject validate() {
        try {
            switch (psTranStat) {
                case StockRequestStatus.OPEN:
                    return validateNew();
                case StockRequestStatus.CONFIRMED:
                    return validateConfirmed();
                case StockRequestStatus.PROCESSED:
                    return validateProcessed();
                case StockRequestStatus.CANCELLED:
                    return validateCancelled();
                case StockRequestStatus.VOID:
                    return validateVoid();
                default:
                    poJSON = new JSONObject();
                    poJSON.put("result", "success");
            }
        } catch (SQLException ex) {
            Logger.getLogger(StockRequestValidator.class.getName()).log(Level.SEVERE, null, ex);
        }

        return poJSON;
    }

    private JSONObject validateNew() throws SQLException {
        poJSON = new JSONObject();
        boolean isRequiredApproval = false;

        if (poMaster.getTransactionDate() == null) {
            poJSON.put("result", "error");
            poJSON.put("message", "Invalid Transaction Date.");
            return poJSON;
        }

        //change transaction date 
        if (poMaster.getTransactionDate().after((Date) poGrider.getServerDate())
                && poMaster.getTransactionDate().before((Date) poGrider.getServerDate())) {
            poJSON.put("message", "Change of transaction date are not allowed.! Approval is Required");
            isRequiredApproval = true;
        }

        if (poMaster.getBranchCode() == null || poMaster.getBranchCode().isEmpty()) {
            poJSON.put("result", "error");
            poJSON.put("message", "Branch is not set.");
            return poJSON;
        }

        int lnDetailCount = 0;
        for (int lnCtr = 0; lnCtr < poDetail.size(); lnCtr++) {
            if (poDetail.get(lnCtr).getStockId() != null
                    && !poDetail.get(lnCtr).getStockId().isEmpty()) {
                lnDetailCount++;
            }
        }

        if (lnDetailCount <= 0) {
            poJSON.put("result", "error");
            poJSON.put("message", "Detail is not set.");
            return poJSON;
        }

        poJSON.put("result", "success");
        poJSON.put("isRequiredApproval", isRequiredApproval);

        return poJSON;
    }

    private JSONObject validateConfirmed() throws SQLException {
        poJSON = new JSONObject();
        boolean isRequiredApproval = false;

        if (poMaster.getTransactionDate() == null) {
            poJSON.put("result", "error");
            poJSON.put("message", "Invalid Transaction Date.");
            return poJSON;
        }

        if (poMaster.getIndustryId() == null) {
            poJSON.put("result", "error");
            poJSON.put("message", "Industry is not set.");
            return poJSON;
        }
        if (poMaster.getCompanyID() == null || poMaster.getCompanyID().isEmpty()) {
            poJSON.put("result", "error");
            poJSON.put("message", "Company is not set.");
            return poJSON;
        }

        int lnDetailCount = 0;
        for (int lnCtr = 0; lnCtr < poDetail.size(); lnCtr++) {
            if (poDetail.get(lnCtr).getStockId() != null
                    && !poDetail.get(lnCtr).getStockId().isEmpty()) {
                lnDetailCount++;
            }
        }

        if (lnDetailCount <= 0) {
            poJSON.put("result", "error");
            poJSON.put("message", "Detail is not set.");
            return poJSON;
        }

        poJSON.put("result", "success");
        poJSON.put("isRequiredApproval", isRequiredApproval);

        return poJSON;
    }

    private JSONObject validateProcessed() {
        poJSON = new JSONObject();

        poJSON.put("result", "success");
        return poJSON;
    }

    private JSONObject validateCancelled() {
        poJSON = new JSONObject();

        poJSON.put("result", "success");
        return poJSON;
    }

    private JSONObject validateVoid() {

        boolean isRequiredApproval = false;

        poJSON = new JSONObject();
        if (pbVoidNeedsApproval && poGrider.getUserLevel() <= UserRight.ENCODER) {
            isRequiredApproval = true;
        }
        poJSON.put("result", "success");
        poJSON.put("isRequiredApproval", isRequiredApproval);

        return poJSON;
    }
}
