import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PdfBillService {

    // Folder where PDF bills will be stored
    private static final String BILL_FOLDER = "E-Bills";


    // ==========================================
    // SAVE E-BILL AS PDF
    // ==========================================

    public static String saveBillAsPDF(
            Cart cart,
            String paymentMethod) {

        try {

            // ----------------------------------
            // Create E-Bills folder
            // ----------------------------------

            File folder =
                    new File(BILL_FOLDER);

            if (!folder.exists()) {
                folder.mkdirs();
            }


            // ----------------------------------
            // Generate unique file name
            // ----------------------------------

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "yyyy-MM-dd_HHmmss"
                    );

            String dateTime =
                    LocalDateTime.now()
                            .format(formatter);


            String fileName =
                    "E-Bill_" +
                            dateTime +
                            ".pdf";


            String filePath =
                    BILL_FOLDER +
                            File.separator +
                            fileName;


            // ----------------------------------
            // Create PDF document
            // ----------------------------------

            Document document =
                    new Document();


            PdfWriter.getInstance(
                    document,
                    new FileOutputStream(filePath)
            );


            document.open();


            // ----------------------------------
            // HEADER
            // ----------------------------------

            Paragraph header =
                    new Paragraph(
                            "====================================\n" +
                                    "        SMART AUTONOMOUS\n" +
                                    "             TROLLEY\n" +
                                    "====================================\n\n"
                    );

            document.add(
                    header
            );


            // ----------------------------------
            // E-BILL TITLE
            // ----------------------------------

            Paragraph billTitle =
                    new Paragraph(
                            "                 E-BILL\n" +
                                    "------------------------------------\n\n"
                    );

            document.add(
                    billTitle
            );


            // ----------------------------------
            // DATE
            // ----------------------------------

            Paragraph date =
                    new Paragraph(
                            "Date: " +
                                    LocalDateTime.now()
                                            .format(
                                                    DateTimeFormatter.ofPattern(
                                                            "dd-MM-yyyy HH:mm:ss"
                                                    )
                                            ) +
                                    "\n\n"
                    );

            document.add(
                    date
            );


            // ----------------------------------
            // PRODUCTS
            // ----------------------------------

            for (CartItem item :
                    cart.getItems()) {

                Product product =
                        item.getProduct();


                String productLine =
                        String.format(
                                "%-18s x%-3d ₹%.2f\n",
                                product.getName(),
                                item.getQuantity(),
                                item.getTotalPrice()
                        );


                document.add(
                        new Paragraph(
                                productLine
                        )
                );
            }


            // ----------------------------------
            // TOTAL
            // ----------------------------------

            document.add(
                    new Paragraph(
                            "\n------------------------------------\n"
                    )
            );


            String total =
                    String.format(
                            "TOTAL:                 ₹%.2f\n",
                            cart.calculateTotal()
                    );


            document.add(
                    new Paragraph(
                            total
                    )
            );


            document.add(
                    new Paragraph(
                            "------------------------------------\n"
                    )
            );


            // ----------------------------------
            // PAYMENT INFORMATION
            // ----------------------------------

            document.add(
                    new Paragraph(
                            "Payment Method: " +
                                    paymentMethod +
                                    "\n"
                    )
            );


            document.add(
                    new Paragraph(
                            "Payment Status: PAID ✓\n\n"
                    )
            );


            // ----------------------------------
            // FOOTER
            // ----------------------------------

            document.add(
                    new Paragraph(
                            "       Thank you for shopping!\n" +
                                    "          Visit us again!\n\n" +
                                    "===================================="
                    )
            );


            // ----------------------------------
            // CLOSE PDF
            // ----------------------------------

            document.close();


            System.out.println(
                    "E-Bill PDF created successfully!"
            );

            System.out.println(
                    "PDF Location: " +
                            filePath
            );


            return filePath;


        } catch (
                Exception e) {

            System.out.println(
                    "Failed to create E-Bill PDF."
            );

            e.printStackTrace();

            return null;
        }
    }
}