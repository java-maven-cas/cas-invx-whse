/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.com.guanzongroup.cas.invx.whse.report;

/**
 *
 * @author Maynard
 */
public interface ReportUtilListener {

    void onReportOpen();

    void onReportClose();

    void onReportPrint();

    void onReportExport();

    void onReportExportPDF();
}
