package lk.taringunarathna.banking.app.web.servlet;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import jakarta.ejb.EJB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.taringunarathna.banking.app.core.model.TransactionRecord;
import lk.taringunarathna.banking.app.core.service.TransferService;

import java.io.IOException;

@WebServlet("/transaction-pdf")
public class TransactionPdfServlet extends HttpServlet {

    @EJB
    private TransferService transactionService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");

        if (idParam == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing transaction ID");
            return;
        }

        long transactionId;
        try {
            transactionId = Long.parseLong(idParam);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid transaction ID format");
            return;
        }

        TransactionRecord tx = transactionService.getTransactionById(transactionId);
        if (tx == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Transaction not found");
            return;
        }

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=transaction_" + transactionId + ".pdf");

        Document document = new Document();
        try {
            PdfWriter.getInstance(document, response.getOutputStream());

            document.open();

            // Add Title
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("Transaction Details", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20f);
            document.add(title);

            // Create Table
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.setSpacingBefore(10f);
            table.setSpacingAfter(10f);

            Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            Font cellFont = FontFactory.getFont(FontFactory.HELVETICA, 12);

            addTableRow(table, "Transaction ID", String.valueOf(tx.getId()), headerFont, cellFont);
            addTableRow(table, "Date", tx.getTimestamp().toString(), headerFont, cellFont);
            addTableRow(table, "Amount", "Rs. " + tx.getAmount(), headerFont, cellFont);
            addTableRow(table, "Status", tx.getStatus(), headerFont, cellFont);
            addTableRow(table, "From Account", String.valueOf(tx.getSourceAccount().getAccountNumber()), headerFont, cellFont);
            addTableRow(table, "To Account", String.valueOf(tx.getDestinationAccount().getAccountNumber()), headerFont, cellFont);

            document.add(table);

            document.close();

        } catch (DocumentException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "PDF generation failed");
        }
    }

    private void addTableRow(PdfPTable table, String key, String value, Font keyFont, Font valueFont) {
        PdfPCell cellKey = new PdfPCell(new Phrase(key, keyFont));
        PdfPCell cellValue = new PdfPCell(new Phrase(value, valueFont));

        cellKey.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cellKey.setPadding(8f);
        cellValue.setPadding(8f);

        table.addCell(cellKey);
        table.addCell(cellValue);
    }
}
