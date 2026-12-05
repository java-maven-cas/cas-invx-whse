package ph.com.guanzongroup.cas.invx.whse.validators;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.constant.UserRight;
import ph.com.guanzongroup.appdriver.iface.GValidator;
import org.json.simple.JSONObject;
import ph.com.guanzongroup.cas.invx.whse.status.InventoryStockIssuanceStatus;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inventory_Transfer_Detail;
import ph.com.guanzongroup.cas.invx.whse.model.Model_Inventory_Transfer_Master;

/**
 * One validator for every industry: the stock issuance rules; the industry copies in cas-inv-warehouse were the same (MC's; the others only logged under MC's name).
 */
public class InventoryStockIssuanceValidator implements GValidator {

    GRiderCAS poGRider;
    String psTranStat;
    JSONObject poJSON;

    Model_Inventory_Transfer_Master poMaster;
    ArrayList<Model_Inventory_Transfer_Detail> paDetail;

    @Override
    public void setApplicationDriver(Object applicationDriver) {
        poGRider = (GRiderCAS) applicationDriver;
    }

    @Override
    public void setTransactionStatus(String transactionStatus) {
        psTranStat = transactionStatus;
    }

    @Override
    public void setMaster(Object value) {
        poMaster = (Model_Inventory_Transfer_Master) value;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void setDetail(ArrayList<Object> value) {
        paDetail = (ArrayList<Model_Inventory_Transfer_Detail>) (ArrayList<?>) value;
    }

    @Override
    public void setOthers(ArrayList<Object> value) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public JSONObject validate() {
        try {
            switch (psTranStat) {
                case InventoryStockIssuanceStatus.OPEN:
                    return validateNew();
                case InventoryStockIssuanceStatus.CONFIRMED:
                    return validateConfirmed();
                case InventoryStockIssuanceStatus.POSTED:
                    return validatePosted();
                case InventoryStockIssuanceStatus.CANCELLED:
                    return validateCancelled();
                case InventoryStockIssuanceStatus.VOID:
                    return validateVoid();
                default:
                    poJSON = new JSONObject();
                    poJSON.put("result", "error");
                    poJSON.put("message", "unsupported function");
            }
        } catch (SQLException ex) {
            Logger.getLogger(InventoryStockIssuanceValidator.class.getName()).log(Level.SEVERE, null, ex);
            poJSON = new JSONObject();
            poJSON.put("result", "error");
            poJSON.put("message", ex.getMessage());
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
        if (poMaster.getTransactionDate().after((Date) poGRider.getServerDate())
                && poMaster.getTransactionDate().before((Date) poGRider.getServerDate())) {
            poJSON.put("message", "Change of transaction date are not allowed.! Approval is Required");
            isRequiredApproval = true;
        }

//        if (poMaster.getIndustryId() == null) {
//            poJSON.put("result", "error");
//            poJSON.put("message", "Industry is not set.");
//            return poJSON;
//        }
        if (poMaster.getCompanyID() == null || poMaster.getCompanyID().isEmpty()) {
            poJSON.put("result", "error");
            poJSON.put("message", "Company is not set.");
            return poJSON;
        }
        if (poMaster.getCategoryId()
                == null || poMaster.getCategoryId().isEmpty()) {
            poJSON.put("result", "error");
            poJSON.put("message", "Category is not set.");
            return poJSON;
        }
        if (poMaster.getBranchCode() == null || poMaster.getBranchCode().isEmpty()) {
            poJSON.put("result", "error");
            poJSON.put("message", "Branch is not set.");
            return poJSON;
        }

        if (poMaster.getDestination() == null || poMaster.getDestination().isEmpty()) {
            poJSON.put("result", "error");
            poJSON.put("message", "Destination is not set.");
            return poJSON;
        }
        if (poMaster.getDeliveryType() != null && poMaster.getDeliveryType().equals("2")) {
            if (poMaster.getTruckId() == null || poMaster.getTruckId().isEmpty()) {
                poJSON.put("result", "error");
                poJSON.put("message", "Trucking is not set.");
                return poJSON;
            }
        }

        int lnDetailCount = 0;
        for (int lnCtr = 0; lnCtr < paDetail.size(); lnCtr++) {
            if (paDetail.get(lnCtr).getStockId() != null
                    && !paDetail.get(lnCtr).getStockId().isEmpty()) {

                if (paDetail.get(lnCtr).getQuantity() != null
                        && paDetail.get(lnCtr).getQuantity() > 0) {
                    lnDetailCount++;
                    return poJSON;
                }
                if (paDetail.get(lnCtr).getSerialID() != null
                        && !paDetail.get(lnCtr).getStockId().isEmpty()) {

                    if (paDetail.get(lnCtr).getQuantity() == null
                            || paDetail.get(lnCtr).getQuantity() < 1) {
                        poJSON.put("result", "error");
                        poJSON.put("message", "Quantity for serialize cannot be divided. Row = " + (lnCtr + 1));
                        return poJSON;
                    }
                }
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
        for (int lnCtr = 0; lnCtr < paDetail.size(); lnCtr++) {
            if (paDetail.get(lnCtr).getStockId() != null
                    && !paDetail.get(lnCtr).getStockId().isEmpty()) {

                lnDetailCount++;
                if (paDetail.get(lnCtr).getQuantity() == null
                        || paDetail.get(lnCtr).getQuantity() <= 0) {
                    poJSON.put("result", "error");
                    poJSON.put("message", "Quantity is not set. Row = " + (lnCtr + 1));
                    return poJSON;
                }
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

    private JSONObject validatePosted() {
        poJSON = new JSONObject();
        boolean isRequiredApproval = false;
//        if (poGRider.getUserLevel() <= UserRight.ENCODER) {
//            isRequiredApproval = true;
//        }

        if (poMaster.getReceivedDate() == null) {
            poJSON.put("result", "error");
            poJSON.put("message", "Invalid Received Transaction Date.");
            return poJSON;
        }

        //validate date
        if (poMaster.getReceivedDate().before(poMaster.getTransactionDate())) {

            poJSON.put("result", "error");
            poJSON.put("message", "Transaction Date is greater than received Date.");
            return poJSON;
        }
        int lnDetailCount = 0;
        for (int lnCtr = 0; lnCtr < paDetail.size(); lnCtr++) {
            if (paDetail.get(lnCtr).getStockId() != null
                    && !paDetail.get(lnCtr).getStockId().isEmpty()) {

                lnDetailCount++;
                if (paDetail.get(lnCtr).getQuantity() == null
                        || paDetail.get(lnCtr).getReceivedQuantity() <= 0) {
                    poJSON.put("result", "error");
                    poJSON.put("message", "Quantity is not set. Row = " + (lnCtr + 1));
                    return poJSON;
                }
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

    private JSONObject validateCancelled() throws SQLException {
        boolean isRequiredApproval = false;
        poJSON = new JSONObject();

//        if (poGRider.getUserLevel() <= UserRight.ENCODER) {
//            isRequiredApproval = true;
//        }
        poJSON.put("result", "success");
        poJSON.put("isRequiredApproval", isRequiredApproval);
        return poJSON;
    }

    private JSONObject validateVoid() throws SQLException {
        boolean isRequiredApproval = false;
        poJSON = new JSONObject();

        if (poGRider.getUserLevel() <= UserRight.ENCODER) {
            isRequiredApproval = true;
        }
        poJSON.put("result", "success");
//        poJSON.put("isRequiredApproval", isRequiredApproval);
        return poJSON;
    }

}
