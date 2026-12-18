import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class WhatsAppService {

    private static final String ACCOUNT_SID =
            System.getenv("TWILIO_ACCOUNT_SID");

    private static final String API_KEY =
            System.getenv("TWILIO_API_KEY");

    private static final String API_SECRET =
            System.getenv("TWILIO_API_SECRET");

    private static final String FROM =
            "whatsapp:+17372508034";

    // CUSTOM SMART TROLLEY TEMPLATE
    private static final String CONTENT_SID =
            System.getenv("TWILIO_CONTENT_SID");


    static {
        if (ACCOUNT_SID == null || ACCOUNT_SID.isEmpty()) {
            throw new RuntimeException("TWILIO_ACCOUNT_SID is missing");
        }

        if (API_KEY == null || API_KEY.isEmpty()) {
            throw new RuntimeException("TWILIO_API_KEY is missing");
        }

        if (API_SECRET == null || API_SECRET.isEmpty()) {
            throw new RuntimeException("TWILIO_API_SECRET is missing");
        }

        Twilio.init(API_KEY, API_SECRET, ACCOUNT_SID);
    }


    public static boolean sendOrderConfirmation(
            String phone,
            String orderId,
            String items,
            String totalAmount,
            String paymentStatus) {

        try {

            System.out.println();
            System.out.println("=================================");
            System.out.println("SENDING CUSTOM WHATSAPP BILL");
            System.out.println("=================================");

            System.out.println("Phone: " + phone);
            System.out.println("Order ID: " + orderId);
            System.out.println("Items: " + items);
            System.out.println("Total: Rs." + totalAmount);
            System.out.println("Payment: " + paymentStatus);


            if (!phone.startsWith("whatsapp:")) {
                phone = "whatsapp:" + phone;
            }


            /*
             * Template variables:
             *
             * {{1}} = Order ID
             * {{2}} = Items
             * {{3}} = Total Amount
             * {{4}} = Payment Status
             */

            String contentVariables =
                    "{"
                            + "\"1\":\"" + escapeJson(orderId) + "\","
                            + "\"2\":\"" + escapeJson(items) + "\","
                            + "\"3\":\"" + escapeJson(totalAmount) + "\","
                            + "\"4\":\"" + escapeJson(paymentStatus) + "\""
                            + "}";


            System.out.println("Content Variables:");
            System.out.println(contentVariables);


            Message message = Message.creator(
                            new PhoneNumber(phone),
                            new PhoneNumber(FROM),
                            (String) null
                    )
                    .setContentSid(CONTENT_SID)
                    .setContentVariables(contentVariables)
                    .create();


            System.out.println();
            System.out.println("Twilio Message SID: "
                    + message.getSid());

            System.out.println("Twilio Status: "
                    + message.getStatus());

            System.out.println("=================================");
            System.out.println("CUSTOM WHATSAPP MESSAGE SENT");
            System.out.println("=================================");

            return true;

        } catch (Exception e) {

            System.out.println();
            System.out.println("=================================");
            System.out.println("CUSTOM WHATSAPP FAILED");
            System.out.println("=================================");

            System.out.println("Error: " + e.getMessage());

            e.printStackTrace();

            return false;
        }
    }


    // Safely handle quotes/backslashes in item names
    private static String escapeJson(String value) {

        if (value == null) {
            return "";
        }

        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }


    // Keep old method for compatibility
    public static boolean sendOrderConfirmation(String phone) {

        return sendOrderConfirmation(
                phone,
                "ORD001",
                "Smart Trolley Order",
                "0",
                "Successful"
        );
    }
}