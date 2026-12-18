# 🛒 Smart Trolley – Smart Retail System

A Java-based Smart Retail System designed to improve the shopping experience through product management, automated cart handling, weight verification, digital billing, QR-based payments, and WhatsApp notifications.

## 📌 Project Overview

The **Smart Trolley – Smart Retail System** aims to make traditional shopping more convenient by integrating software-based retail management with smart shopping features.

The application provides a graphical interface for managing customers, products, shopping carts, purchases, billing, and purchase history. It also includes product recommendations, QR code generation for UPI payments, and WhatsApp order notifications using Twilio.

## 🎯 Objectives

- Simplify the shopping and checkout process.
- Provide efficient product and customer management.
- Maintain shopping cart and purchase records.
- Support product weight verification.
- Generate digital bills automatically.
- Enable QR-based UPI payment workflows.
- Provide WhatsApp order confirmation and notifications.
- Explore the integration of smart hardware with retail software.

## ✨ Key Features

### 1. Customer Management
- Customer registration.
- Customer information management.
- Login functionality.

### 2. Product Management
- Product catalogue management.
- Product details including price, weight, quantity, and barcode.
- Product repository and database integration.

### 3. Smart Shopping Cart
- Add products to the shopping cart.
- Manage cart items.
- Calculate purchase totals.
- Handle checkout operations.

### 4. Weight Verification
- Product weight verification functionality.
- Weight validation during the shopping process.

### 5. Product Recommendation
- Category-based product recommendations.
- Recommendation engine.
- Recommendation history management.

### 6. Automated Billing
- Generate digital PDF bills.
- Maintain purchase records and history.
- Calculate purchase totals.

### 7. QR-Based Payment
- Generate UPI payment QR codes.
- Include transaction amount in the payment QR payload.

### 8. WhatsApp Integration
- Twilio-based WhatsApp messaging.
- Order confirmation notifications.
- Incoming WhatsApp webhook handling.

### 9. Database Management
- SQLite database integration.
- Customer, product, and purchase data management.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Core application development |
| Java Swing / AWT | Graphical user interface |
| Maven | Dependency and build management |
| SQLite | Database management |
| JDBC | Database connectivity |
| ZXing | Barcode and QR code generation |
| Twilio API | WhatsApp integration |
| OpenPDF | PDF bill generation |
| Git & GitHub | Version control |

## 🏗️ Project Structure

```text
SmartRetailSystem/
│
├── src/
│   ├── Cart.java
│   ├── CartItem.java
│   ├── Category.java
│   ├── Checkout.java
│   ├── Customer.java
│   ├── CustomerFrame.java
│   ├── CustomerRegistration.java
│   ├── Database.java
│   ├── DatabaseInitializer.java
│   ├── Login.java
│   ├── LoginFrame.java
│   ├── Main.java
│   ├── MainFrame.java
│   ├── PdfBillService.java
│   ├── Product.java
│   ├── ProductFrame.java
│   ├── ProductRepository.java
│   ├── Purchase.java
│   ├── PurchaseHistory.java
│   ├── Recommendation.java
│   ├── RecommendationEngine.java
│   ├── TrolleyGUI.java
│   ├── TrolleyServer.java
│   ├── WhatsAppService.java
│   │
│   ├── exceptions/
│   ├── interfaces/
│   └── validation/
│
├── pom.xml
├── .gitignore
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites

- Java Development Kit (JDK) 25
- Apache Maven
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/Shivani160207/smart-trolley-smart-retail-system.git
```

### 2. Navigate to the Project

```bash
cd smart-trolley-smart-retail-system
```

### 3. Configure Environment Variables

The application uses environment variables for sensitive configuration.

Configure the following variables before running the application:

| Variable | Purpose |
|---|---|
| `TWILIO_ACCOUNT_SID` | Twilio account identifier |
| `TWILIO_API_KEY` | Twilio API key |
| `TWILIO_API_SECRET` | Twilio API secret |
| `TWILIO_CONTENT_SID` | WhatsApp message template identifier |
| `SMART_TROLLEY_UPI_ID` | UPI payment identifier |
| `SMART_TROLLEY_ADMIN_USER` | Admin login username |
| `SMART_TROLLEY_ADMIN_PASSWORD` | Admin login password |

For Windows PowerShell, use:

```powershell
$env:TWILIO_ACCOUNT_SID = "your_account_sid"
$env:TWILIO_API_KEY = "your_api_key"
$env:TWILIO_API_SECRET = "your_api_secret"
$env:TWILIO_CONTENT_SID = "your_content_sid"
$env:SMART_TROLLEY_UPI_ID = "your_upi_id"
$env:SMART_TROLLEY_ADMIN_USER = "your_admin_username"
$env:SMART_TROLLEY_ADMIN_PASSWORD = "your_admin_password"
```

**Important:** Replace the placeholders with your own configuration values. Never upload credentials, private payment information, or API secrets to GitHub.

### 4. Build the Project

```bash
mvn clean package
```

### 5. Run the Application

The Maven Shade Plugin is configured to create an executable JAR.

```bash
java -jar target/SmartRetailSystem-1.0.jar
```

## 🔐 Security Note

This project is a prototype intended for academic and demonstration purposes.

Before real-world deployment, authentication, password storage, payment processing, API security, and customer data protection should be strengthened and reviewed.

## 🔮 Future Enhancements

- Integration with Raspberry Pi Pico W and ESP32-CAM.
- Hardware-based barcode scanning.
- Real-time load-cell integration using HX711.
- Live trolley weight monitoring.
- Improved recommendation algorithms.
- Enhanced payment verification.
- Cloud-based database and analytics dashboard.
- Improved authentication and security mechanisms.

*Note: The current GitHub repository contains the Java/Maven software source code. Separate microcontroller firmware files were not included in this upload.*

## 👩‍💻 Author

**Shivani Ballani**

B.Tech – Artificial Intelligence and Data Science

Alliance University

- GitHub: https://github.com/Shivani160207
- LinkedIn: https://www.linkedin.com/in/shivani-ballani-6b8a37318/

## 📄 License

This project is available for educational and portfolio purposes. A formal open-source license can be added if the project is intended for public reuse.
