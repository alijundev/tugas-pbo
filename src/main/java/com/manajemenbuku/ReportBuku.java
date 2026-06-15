package com.manajemenbuku;

import java.sql.Connection;

import static com.manajemenbuku.DatabaseConnection.getConnection;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

public class ReportBuku {
    public static void generateReport() {
        try {
            Connection conn = getConnection();

            JasperReport report =
                JasperCompileManager.compileReport(
                    ReportBuku.class.getClassLoader()
                        .getResourceAsStream("laporan_buku.jrxml")
                );

            JasperPrint print =
                JasperFillManager.fillReport(report, null, conn);

            JasperExportManager.exportReportToPdfFile(
                print,
                "laporan_buku.pdf"
            );

            System.out.println("PDF berhasil dibuat!");
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
