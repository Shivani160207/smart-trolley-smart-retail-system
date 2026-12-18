import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;


public class TrolleyServer {

    private static final int PORT = 8080;

    private static ProductRepository repository;

    private static volatile Product latestProduct = null;


    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {

        System.out.println();
        System.out.println("############################################");
        System.out.println("#        SMART TROLLEY SERVER             #");
        System.out.println("############################################");
        System.out.println();

        try {

            repository = new ProductRepository();

            System.out.println("=================================");
            System.out.println("       SMART TROLLEY SERVER");
            System.out.println("=================================");

            System.out.println("Starting server...");

            ServerSocket serverSocket =
                    new ServerSocket(
                            PORT,
                            50,
                            InetAddress.getByName("0.0.0.0")
                    );

            System.out.println();
            System.out.println(
                    "Server started on port " + PORT
            );

            System.out.println(
                    "Listening on 0.0.0.0:" + PORT
            );

            System.out.println(
                    "Network access ENABLED"
            );

            System.out.println();
            System.out.println("Available endpoints:");
            System.out.println("  /latest");
            System.out.println("  /scan?barcode=...");
            System.out.println("  /test?message=...");
            System.out.println("  /paymentqr?amount=...");
            System.out.println("  /whatsapp?phone=...");
            System.out.println("  /whatsapp/incoming");
            System.out.println();

            System.out.println("=================================");


            while (true) {

                Socket clientSocket =
                        serverSocket.accept();

                System.out.println();
                System.out.println(
                        "Client connected: "
                                + clientSocket.getInetAddress()
                );

                new Thread(
                        () -> handleClient(clientSocket)
                ).start();
            }

        } catch (Exception e) {

            System.out.println();
            System.out.println("SERVER ERROR:");
            e.printStackTrace();
        }
    }


    // =====================================================
    // HANDLE CLIENT
    // =====================================================

    private static void handleClient(
            Socket clientSocket
    ) {

        try {

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    clientSocket.getInputStream()
                            )
                    );

            OutputStream output =
                    clientSocket.getOutputStream();


            // -------------------------------------------------
            // REQUEST LINE
            // -------------------------------------------------

            String requestLine =
                    reader.readLine();


            if (requestLine == null) {

                clientSocket.close();
                return;
            }


            System.out.println(
                    "Request: " + requestLine
            );


            // -------------------------------------------------
            // HTTP METHOD
            // -------------------------------------------------

            String[] requestParts =
                    requestLine.split(" ");

            String method = "GET";

            if (requestParts.length >= 1) {
                method = requestParts[0];
            }


            // -------------------------------------------------
            // READ HTTP HEADERS
            // -------------------------------------------------

            String line;

            int contentLength = 0;

            while ((line = reader.readLine()) != null) {

                if (line.isEmpty()) {
                    break;
                }

                String lower =
                        line.toLowerCase(Locale.ROOT);

                if (lower.startsWith("content-length:")) {

                    try {

                        contentLength =
                                Integer.parseInt(
                                        line.substring(
                                                line.indexOf(":") + 1
                                        ).trim()
                                );

                    } catch (Exception ignored) {
                    }
                }
            }


            // -------------------------------------------------
            // READ POST BODY
            // -------------------------------------------------

            String requestBody = "";

            if ("POST".equalsIgnoreCase(method)
                    && contentLength > 0) {

                char[] bodyChars =
                        new char[contentLength];

                int totalRead = 0;

                while (totalRead < contentLength) {

                    int read =
                            reader.read(
                                    bodyChars,
                                    totalRead,
                                    contentLength - totalRead
                            );

                    if (read == -1) {
                        break;
                    }

                    totalRead += read;
                }

                requestBody =
                        new String(
                                bodyChars,
                                0,
                                totalRead
                        );
            }


            // -------------------------------------------------
            // GET PATH
            // -------------------------------------------------

            String path =
                    getPath(requestLine);


            System.out.println(
                    "Method: " + method
            );

            System.out.println(
                    "Path: " + path
            );


            if (!requestBody.isEmpty()) {

                System.out.println(
                        "POST Body: " + requestBody
                );
            }


            // =================================================
            // DEBUG
            // =================================================

            System.out.println(
                    "DEBUG: Path received = ["
                            + path
                            + "]"
            );


            System.out.println(
                    "DEBUG: WhatsApp match = "
                            + path.startsWith("/whatsapp")
            );


            // =================================================
            // SCAN
            // =================================================

            if (path.startsWith("/scan")) {

                System.out.println(
                        "ROUTE: SCAN"
                );

                handleScan(
                        path,
                        output
                );
            }


            // =================================================
            // LATEST
            // =================================================

            else if (path.equals("/latest")) {

                System.out.println(
                        "ROUTE: LATEST"
                );

                handleLatest(output);
            }


            // =================================================
            // TEST
            // =================================================

            else if (path.startsWith("/test")) {

                System.out.println(
                        "ROUTE: TEST"
                );

                handleTest(
                        path,
                        output
                );
            }


            // =================================================
            // PAYMENT QR
            // =================================================

            else if (path.startsWith("/paymentqr")) {

                System.out.println(
                        "ROUTE: PAYMENT QR"
                );

                handlePaymentQR(
                        path,
                        output
                );
            }


            // =================================================
            // WHATSAPP INCOMING WEBHOOK
            //
            // IMPORTANT:
            // This must come BEFORE /whatsapp
            // =================================================

            else if (
                    path.startsWith(
                            "/whatsapp/incoming"
                    )
            ) {

                System.out.println();
                System.out.println(
                        "########################################"
                );
                System.out.println(
                        "### WHATSAPP INCOMING WEBHOOK ###"
                );
                System.out.println(
                        "########################################"
                );

                handleWhatsAppIncoming(
                        path,
                        requestBody,
                        output
                );
            }


            // =================================================
            // WHATSAPP OUTBOUND
            // =================================================

            else if (path.startsWith("/whatsapp")) {

                System.out.println();
                System.out.println(
                        "########################################"
                );
                System.out.println(
                        "### ENTERED WHATSAPP HANDLER ###"
                );
                System.out.println(
                        "########################################"
                );

                handleWhatsApp(
                        path,
                        output
                );
            }


            // =================================================
            // HOME
            // =================================================

            else {

                System.out.println(
                        "ROUTE: HOME / UNKNOWN"
                );

                sendResponse(
                        output,
                        "Smart Trolley Server Running"
                );
            }


            output.flush();

            clientSocket.close();


        } catch (Exception e) {

            System.out.println(
                    "CLIENT ERROR:"
            );

            e.printStackTrace();

            try {
                clientSocket.close();
            } catch (Exception ignored) {
            }
        }
    }


    // =====================================================
    // HANDLE SCAN
    // =====================================================

    private static void handleScan(
            String path,
            OutputStream output
    ) {

        try {

            String barcode =
                    getQueryParameter(
                            path,
                            "barcode"
                    );


            System.out.println(
                    "Barcode received: "
                            + barcode
            );


            if (barcode == null ||
                    barcode.isEmpty()) {

                sendResponse(
                        output,
                        "ERROR|Barcode missing"
                );

                return;
            }


            Product product =
                    repository.findProduct(
                            barcode
                    );


            if (product != null) {

                latestProduct = product;


                System.out.println(
                        "Product found:"
                );

                System.out.println(
                        "ID: "
                                + product.getId()
                );

                System.out.println(
                        "Name: "
                                + product.getName()
                );

                System.out.println(
                        "Price: "
                                + product.getPrice()
                );

                System.out.println(
                        "Weight: "
                                + product.getWeight()
                );

                System.out.println(
                        "Barcode: "
                                + product.getBarcode()
                );


                sendResponse(
                        output,
                        productToString(product)
                );


            } else {

                System.out.println(
                        "Product not found"
                );

                sendResponse(
                        output,
                        "NONE"
                );
            }


        } catch (Exception e) {

            System.out.println(
                    "SCAN ERROR:"
            );

            e.printStackTrace();


            sendResponse(
                    output,
                    "ERROR|Server error"
            );
        }
    }


    // =====================================================
    // HANDLE LATEST
    // =====================================================

    private static void handleLatest(
            OutputStream output
    ) {

        try {

            if (latestProduct == null) {

                sendResponse(
                        output,
                        "NONE"
                );

                return;
            }


            String response =
                    productToString(
                            latestProduct
                    );


            System.out.println(
                    "Sending latest product: "
                            + response
            );


            sendResponse(
                    output,
                    response
            );


        } catch (Exception e) {

            System.out.println(
                    "LATEST ERROR:"
            );

            e.printStackTrace();


            sendResponse(
                    output,
                    "NONE"
            );
        }
    }


    // =====================================================
    // HANDLE TEST
    // =====================================================

    private static void handleTest(
            String path,
            OutputStream output
    ) {

        String message =
                getQueryParameter(
                        path,
                        "message"
                );


        if (message == null) {
            message = "";
        }


        System.out.println(
                "TEST MESSAGE: "
                        + message
        );


        sendResponse(
                output,
                "Message received: "
                        + message
        );
    }


    // =====================================================
    // HANDLE WHATSAPP OUTBOUND
    // =====================================================

    private static void handleWhatsApp(
            String path,
            OutputStream output
    ) {

        try {

            System.out.println(
                    "WHATSAPP: Processing request..."
            );


            // -------------------------------------------------
            // PHONE
            // -------------------------------------------------

            String phone =
                    getQueryParameter(
                            path,
                            "phone"
                    );


            // -------------------------------------------------
            // ORDER ID
            // -------------------------------------------------

            String orderId =
                    getQueryParameter(
                            path,
                            "orderId"
                    );


            // -------------------------------------------------
            // ITEMS
            // -------------------------------------------------

            String items =
                    getQueryParameter(
                            path,
                            "items"
                    );


            // -------------------------------------------------
            // TOTAL
            // -------------------------------------------------

            String totalAmount =
                    getQueryParameter(
                            path,
                            "total"
                    );


            // -------------------------------------------------
            // PAYMENT
            // -------------------------------------------------

            String paymentStatus =
                    getQueryParameter(
                            path,
                            "payment"
                    );


            System.out.println(
                    "WHATSAPP: Phone = ["
                            + phone
                            + "]"
            );

            System.out.println(
                    "WHATSAPP: Order ID = ["
                            + orderId
                            + "]"
            );

            System.out.println(
                    "WHATSAPP: Items = ["
                            + items
                            + "]"
            );

            System.out.println(
                    "WHATSAPP: Total = ["
                            + totalAmount
                            + "]"
            );

            System.out.println(
                    "WHATSAPP: Payment = ["
                            + paymentStatus
                            + "]"
            );


            // -------------------------------------------------
            // DEFAULT VALUES
            // -------------------------------------------------

            if (orderId == null ||
                    orderId.trim().isEmpty()) {

                orderId = "ORD001";
            }


            if (items == null ||
                    items.trim().isEmpty()) {

                items = "Smart Trolley Items";
            }


            if (totalAmount == null ||
                    totalAmount.trim().isEmpty()) {

                totalAmount = "0";
            }


            if (paymentStatus == null ||
                    paymentStatus.trim().isEmpty()) {

                paymentStatus = "Successful";
            }


            // -------------------------------------------------
            // PHONE VALIDATION
            // -------------------------------------------------

            if (phone == null ||
                    phone.trim().isEmpty()) {

                System.out.println(
                        "WHATSAPP ERROR: Phone missing"
                );

                sendResponse(
                        output,
                        "ERROR|Phone number missing"
                );

                return;
            }


            System.out.println();
            System.out.println(
                    "Sending WhatsApp confirmation to: "
                            + phone
            );


            // -------------------------------------------------
            // SEND WHATSAPP
            // -------------------------------------------------

            boolean sent =
                    WhatsAppService
                            .sendOrderConfirmation(
                                    phone,
                                    orderId,
                                    items,
                                    totalAmount,
                                    paymentStatus
                            );


            System.out.println(
                    "WhatsApp service returned: "
                            + sent
            );


            if (sent) {

                System.out.println(
                        "WHATSAPP SUCCESS"
                );

                sendResponse(
                        output,
                        "WHATSAPP_SENT"
                );

            } else {

                System.out.println(
                        "WHATSAPP FAILED"
                );

                sendResponse(
                        output,
                        "WHATSAPP_FAILED"
                );
            }


        } catch (Exception e) {

            System.out.println(
                    "WHATSAPP SERVER ERROR:"
            );

            e.printStackTrace();


            sendResponse(
                    output,
                    "ERROR|WhatsApp server error"
            );
        }
    }


    // =====================================================
    // HANDLE WHATSAPP INCOMING WEBHOOK
    // =====================================================

    private static void handleWhatsAppIncoming(
            String path,
            String requestBody,
            OutputStream output
    ) {

        try {

            System.out.println();
            System.out.println(
                    "========== INCOMING WHATSAPP =========="
            );


            // -------------------------------------------------
            // Twilio sends these as POST form parameters
            // -------------------------------------------------

            String from =
                    getFormParameter(
                            requestBody,
                            "From"
                    );


            String body =
                    getFormParameter(
                            requestBody,
                            "Body"
                    );


            String profileName =
                    getFormParameter(
                            requestBody,
                            "ProfileName"
                    );


            String messageSid =
                    getFormParameter(
                            requestBody,
                            "MessageSid"
                    );


            // -------------------------------------------------
            // Also support GET parameters for testing
            // -------------------------------------------------

            if (from == null ||
                    from.isEmpty()) {

                from =
                        getQueryParameter(
                                path,
                                "From"
                        );
            }


            if (body == null ||
                    body.isEmpty()) {

                body =
                        getQueryParameter(
                                path,
                                "Body"
                        );
            }


            if (profileName == null ||
                    profileName.isEmpty()) {

                profileName =
                        getQueryParameter(
                                path,
                                "ProfileName"
                        );
            }


            // -------------------------------------------------
            // PRINT INCOMING DATA
            // -------------------------------------------------

            System.out.println(
                    "From        : "
                            + from
            );

            System.out.println(
                    "ProfileName : "
                            + profileName
            );

            System.out.println(
                    "Message     : "
                            + body
            );

            System.out.println(
                    "Message SID : "
                            + messageSid
            );


            // -------------------------------------------------
            // DEFAULT NAME
            // -------------------------------------------------

            if (profileName == null ||
                    profileName.trim().isEmpty()) {

                profileName = "Customer";
            }


            if (body == null) {
                body = "";
            }


            // -------------------------------------------------
            // CUSTOM REPLY
            // -------------------------------------------------

            String reply =
                    "Smart Trolley\n\n"
                            + "Hello "
                            + profileName
                            + "! 👋\n\n"
                            + "Welcome to Smart Trolley.\n\n"
                            + "Your trolley is ready for shopping.\n"
                            + "Scan products and add them to your cart.\n\n"
                            + "Thank you for shopping with us! 🛒";


            System.out.println();
            System.out.println(
                    "Custom reply:"
            );

            System.out.println(
                    reply
            );


            // -------------------------------------------------
            // TWILIO TWIML RESPONSE
            // -------------------------------------------------

            String twiml =
                    "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
                            + "<Response>"
                            + "<Message>"
                            + escapeXml(reply)
                            + "</Message>"
                            + "</Response>";


            sendXmlResponse(
                    output,
                    twiml
            );


            System.out.println(
                    "======================================="
            );


        } catch (Exception e) {

            System.out.println();
            System.out.println(
                    "WHATSAPP INCOMING ERROR:"
            );

            e.printStackTrace();


            sendResponse(
                    output,
                    "Webhook error"
            );
        }
    }


    // =====================================================
    // HANDLE PAYMENT QR
    // =====================================================

    private static void handlePaymentQR(
            String path,
            OutputStream output
    ) {

        try {

            String amount =
                    getQueryParameter(
                            path,
                            "amount"
                    );


            if (amount == null ||
                    amount.isEmpty()) {

                amount = "0";
            }


            double amountValue =
                    Double.parseDouble(amount);


            String formattedAmount =
                    String.format(
                            Locale.US,
                            "%.2f",
                            amountValue
                    );


            System.out.println();
            System.out.println(
                    "Generating payment QR..."
            );

            System.out.println(
                    "Amount: Rs."
                            + formattedAmount
            );


            String qr =
                    generatePaymentQR(
                            formattedAmount
                    );


            sendResponse(
                    output,
                    qr
            );


        } catch (Exception e) {

            System.out.println(
                    "Payment QR error:"
            );

            e.printStackTrace();


            sendResponse(
                    output,
                    "ERROR"
            );
        }
    }


    // =====================================================
    // GENERATE PAYMENT QR
    // =====================================================

    private static String generatePaymentQR(
            String amount
    ) throws WriterException {


        String upiId = System.getenv("SMART_TROLLEY_UPI_ID");

        if (upiId == null || upiId.trim().isEmpty()) {
                throw new IllegalStateException(
                        "SMART_TROLLEY_UPI_ID environment variable is missing"
                );
        }
        String merchantName =
                "Smart Trolley";


        String payload =
                "upi://pay"
                        + "?pa="
                        + upiId
                        + "&pn="
                        + URLEncoder.encode(
                        merchantName,
                        StandardCharsets.UTF_8
                )
                        + "&am="
                        + amount
                        + "&cu=INR";


        System.out.println(
                "UPI Payload:"
        );

        System.out.println(
                payload
        );


        Map<EncodeHintType, Object> hints =
                new EnumMap<>(
                        EncodeHintType.class
                );


        hints.put(
                EncodeHintType.MARGIN,
                0
        );


        QRCodeWriter writer =
                new QRCodeWriter();


        int qrSize = 41;


        BitMatrix matrix =
                writer.encode(
                        payload,
                        BarcodeFormat.QR_CODE,
                        qrSize,
                        qrSize,
                        hints
                );


        int width =
                matrix.getWidth();


        int height =
                matrix.getHeight();


        System.out.println(
                "QR size: "
                        + width
                        + " x "
                        + height
        );


        StringBuilder result =
                new StringBuilder();


        result.append(width);
        result.append("|");
        result.append(height);
        result.append("\n");


        for (
                int y = 0;
                y < height;
                y++
        ) {

            for (
                    int x = 0;
                    x < width;
                    x++
            ) {

                if (matrix.get(x, y)) {

                    result.append("1");

                } else {

                    result.append("0");
                }
            }

            result.append("\n");
        }


        System.out.println(
                "QR matrix generated successfully!"
        );


        return result.toString();
    }


    // =====================================================
    // PRODUCT TO STRING
    // =====================================================

    private static String productToString(
            Product product
    ) {

        return product.getId()
                + "|"
                + product.getName()
                + "|"
                + product.getPrice()
                + "|"
                + product.getWeight()
                + "|"
                + product.getBarcode();
    }


    // =====================================================
    // GET PATH
    // =====================================================

    private static String getPath(
            String requestLine
    ) {

        try {

            String[] parts =
                    requestLine.split(" ");


            if (parts.length >= 2) {

                return parts[1];
            }


        } catch (Exception e) {

            e.printStackTrace();
        }


        return "/";
    }


    // =====================================================
    // GET QUERY PARAMETER
    // =====================================================

    private static String getQueryParameter(
            String path,
            String parameter
    ) {

        try {

            int questionMark =
                    path.indexOf("?");


            if (questionMark == -1) {

                return null;
            }


            String query =
                    path.substring(
                            questionMark + 1
                    );


            return getFormParameter(
                    query,
                    parameter
            );


        } catch (Exception e) {

            e.printStackTrace();
        }


        return null;
    }


    // =====================================================
    // GET FORM PARAMETER
    //
    // Works for:
    // phone=...
    // Body=Hello
    // From=whatsapp%3A%2B91...
    // =====================================================

    private static String getFormParameter(
            String data,
            String parameter
    ) {

        try {

            if (data == null ||
                    data.isEmpty()) {

                return null;
            }


            String[] pairs =
                    data.split("&");


            for (String pair : pairs) {

                String[] keyValue =
                        pair.split(
                                "=",
                                2
                        );


                if (keyValue.length == 2 &&
                        keyValue[0].equals(parameter)) {

                    return URLDecoder.decode(
                            keyValue[1],
                            StandardCharsets.UTF_8
                    );
                }
            }


        } catch (Exception e) {

            e.printStackTrace();
        }


        return null;
    }


    // =====================================================
    // ESCAPE XML
    // =====================================================

    private static String escapeXml(
            String text
    ) {

        if (text == null) {

            return "";
        }


        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;")
                .replace("\n", "&#10;");
    }


    // =====================================================
    // SEND NORMAL RESPONSE
    // =====================================================

    private static void sendResponse(
            OutputStream output,
            String response
    ) {

        try {

            byte[] data =
                    response.getBytes(
                            StandardCharsets.UTF_8
                    );


            String header =
                    "HTTP/1.1 200 OK\r\n"
                            + "Content-Type: text/plain; charset=UTF-8\r\n"
                            + "Access-Control-Allow-Origin: *\r\n"
                            + "Content-Length: "
                            + data.length
                            + "\r\n"
                            + "Connection: close\r\n"
                            + "\r\n";


            output.write(
                    header.getBytes(
                            StandardCharsets.UTF_8
                    )
            );


            output.write(data);

            output.flush();


        } catch (Exception e) {

            System.out.println(
                    "SEND RESPONSE ERROR:"
            );

            e.printStackTrace();
        }
    }


    // =====================================================
    // SEND XML RESPONSE
    // =====================================================

    private static void sendXmlResponse(
            OutputStream output,
            String response
    ) {

        try {

            byte[] data =
                    response.getBytes(
                            StandardCharsets.UTF_8
                    );


            String header =
                    "HTTP/1.1 200 OK\r\n"
                            + "Content-Type: text/xml; charset=UTF-8\r\n"
                            + "Content-Length: "
                            + data.length
                            + "\r\n"
                            + "Connection: close\r\n"
                            + "\r\n";


            output.write(
                    header.getBytes(
                            StandardCharsets.UTF_8
                    )
            );


            output.write(data);

            output.flush();


        } catch (Exception e) {

            System.out.println(
                    "SEND XML RESPONSE ERROR:"
            );

            e.printStackTrace();
        }
    }
}