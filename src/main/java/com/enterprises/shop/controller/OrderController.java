package com.enterprises.shop.controller;

import com.enterprises.shop.model.Order;
import com.enterprises.shop.model.OrderItem;
import com.enterprises.shop.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = {"http://localhost:4200", "http://127.0.0.1:4200"})
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(@RequestBody Order order) {
        try {
            Order saved = orderService.placeOrder(order);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(orderService.getById(id));
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Simple invoice generator that returns a PDF blob.
     * This uses a simple text->PDF approach using iText or similar.
     * Add iText (or OpenPDF) dependency in pom.xml for this to work.
     */
    @GetMapping("/invoice/{id}")
    public ResponseEntity<byte[]> generateStylishInvoice(@PathVariable Long id) {
        Order order = orderService.getById(id);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try {
            com.lowagie.text.Document document = new com.lowagie.text.Document();
            com.lowagie.text.pdf.PdfWriter.getInstance(document, baos);

            document.open();

            // ========= COMPANY HEADER =========
            com.lowagie.text.Font titleFont = new com.lowagie.text.Font(
                    com.lowagie.text.Font.HELVETICA, 22, com.lowagie.text.Font.BOLD
            );

            com.lowagie.text.Font normal = new com.lowagie.text.Font(
                    com.lowagie.text.Font.HELVETICA, 11, com.lowagie.text.Font.NORMAL
            );

            // Company Name
            com.lowagie.text.Paragraph company = new com.lowagie.text.Paragraph("MAHALAXMI HARDWARE SHOP", titleFont);
            company.setAlignment(com.lowagie.text.Element.ALIGN_CENTER);
            document.add(company);

            // Address
            com.lowagie.text.Paragraph addr = new com.lowagie.text.Paragraph(
                    "Near Laxmi Padia, Padmapur, Keonjhar\nPhone: +91-8895557070", normal
            );
            addr.setAlignment(com.lowagie.text.Element.ALIGN_CENTER);
            document.add(addr);

            document.add(new com.lowagie.text.Paragraph(" "));

            // ========= INVOICE TITLE =========
            com.lowagie.text.Font invoiceFont = new com.lowagie.text.Font(
                    com.lowagie.text.Font.HELVETICA, 18, com.lowagie.text.Font.BOLD
            );
            com.lowagie.text.Paragraph invoiceHeading = new com.lowagie.text.Paragraph("INVOICE", invoiceFont);
            invoiceHeading.setAlignment(com.lowagie.text.Element.ALIGN_CENTER);
            document.add(invoiceHeading);

            document.add(new com.lowagie.text.Paragraph(" "));

            // ========= CUSTOMER DETAILS =========
            com.lowagie.text.pdf.PdfPTable cust = new com.lowagie.text.pdf.PdfPTable(2);
            cust.setWidthPercentage(100);

            cust.addCell("Order No:");
            cust.addCell(order.getOrderNumber());

            cust.addCell("Customer:");
            cust.addCell(order.getCustomerName());

            cust.addCell("Phone:");
            cust.addCell(order.getPhoneNumber());

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            String formattedDate = order.getCreatedAt().format(formatter);
            cust.addCell("Date:");
            cust.addCell(formattedDate);

            document.add(cust);

            document.add(new com.lowagie.text.Paragraph(" "));


            // ========= ITEMS TABLE =========

            com.lowagie.text.pdf.PdfPTable table = new com.lowagie.text.pdf.PdfPTable(4);
            table.setWidthPercentage(100);

            // Stylish header cells
            com.lowagie.text.pdf.PdfPCell h1 = new com.lowagie.text.pdf.PdfPCell(
                    new com.lowagie.text.Phrase("Product")
            );
            com.lowagie.text.pdf.PdfPCell h2 = new com.lowagie.text.pdf.PdfPCell(
                    new com.lowagie.text.Phrase("Price")
            );
            com.lowagie.text.pdf.PdfPCell h3 = new com.lowagie.text.pdf.PdfPCell(
                    new com.lowagie.text.Phrase("Qty")
            );
            com.lowagie.text.pdf.PdfPCell h4 = new com.lowagie.text.pdf.PdfPCell(
                    new com.lowagie.text.Phrase("Total")
            );

            h1.setBackgroundColor(new java.awt.Color(230, 230, 230));
            h2.setBackgroundColor(new java.awt.Color(230, 230, 230));
            h3.setBackgroundColor(new java.awt.Color(230, 230, 230));
            h4.setBackgroundColor(new java.awt.Color(230, 230, 230));

            h1.setPadding(8);
            h2.setPadding(8);
            h3.setPadding(8);
            h4.setPadding(8);

            table.addCell(h1);
            table.addCell(h2);
            table.addCell(h3);
            table.addCell(h4);

            // Add items
            for (OrderItem item : order.getItems()) {
                table.addCell(item.getProductName());
                table.addCell("₹ " + item.getPrice());
                table.addCell(String.valueOf(item.getQuantity()));
                table.addCell("₹ " +
                        item.getPrice().multiply(new java.math.BigDecimal(item.getQuantity()))
                );
            }

            document.add(table);

            document.add(new com.lowagie.text.Paragraph(" "));


            // ========= TOTAL SUMMARY BOX =========

            com.lowagie.text.pdf.PdfPTable summary = new com.lowagie.text.pdf.PdfPTable(2);
            summary.setWidthPercentage(40);
            summary.setHorizontalAlignment(com.lowagie.text.Element.ALIGN_RIGHT);

            com.lowagie.text.pdf.PdfPCell left = new com.lowagie.text.pdf.PdfPCell(new com.lowagie.text.Phrase("Grand Total"));
            com.lowagie.text.pdf.PdfPCell right = new com.lowagie.text.pdf.PdfPCell(new com.lowagie.text.Phrase("₹ " + order.getTotal()));

            left.setPadding(8);
            right.setPadding(8);

            left.setBackgroundColor(new java.awt.Color(240, 240, 240));

            summary.addCell(left);
            summary.addCell(right);

            document.add(summary);

            document.add(new com.lowagie.text.Paragraph(" "));


            // ========= SIGNATURE AREA =========
            com.lowagie.text.Paragraph sign = new com.lowagie.text.Paragraph("Authorized Signature\n\n__________________________");
            sign.setAlignment(com.lowagie.text.Element.ALIGN_RIGHT);
            document.add(sign);

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
//        headers.setContentDispositionFormData("attachment", "invoice_" + id + ".pdf");
        headers.add("Content-Disposition", "inline; filename=invoice_" + id + ".pdf");

        return ResponseEntity.ok().headers(headers).body(baos.toByteArray());
    }

}
