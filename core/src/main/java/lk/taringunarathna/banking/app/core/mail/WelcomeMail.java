package lk.taringunarathna.banking.app.core.mail;

import jakarta.mail.Message;
import jakarta.mail.internet.InternetAddress;

public class WelcomeMail extends Mailable {

    private String to;
    private String username;
    private String accountNumber;
    private String password;

    public WelcomeMail(String to, String username, Integer accountNumber, String password) {
        this.to = to;
        this.username = username;
        this.accountNumber = String.valueOf(accountNumber);
        this.password = password;
    }

    @Override
    public void build(Message message) throws Exception {
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
        message.setSubject("🎉 Welcome to Our Bank - Your Account Details");

        String htmlContent = "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <title>Welcome to National Banking</title>\n" +
                "    <style>\n" +
                "        body {\n" +
                "            background-color: #eef2f5;\n" +
                "            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;\n" +
                "            padding: 40px 0;\n" +
                "        }\n" +
                "        .email-container {\n" +
                "            max-width: 600px;\n" +
                "            margin: auto;\n" +
                "            background: #ffffff;\n" +
                "            border-radius: 10px;\n" +
                "            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);\n" +
                "            padding: 30px 40px;\n" +
                "        }\n" +
                "        .header {\n" +
                "            text-align: center;\n" +
                "            padding-bottom: 20px;\n" +
                "        }\n" +
                "        .header h1 {\n" +
                "            color: #0061D2;\n" +
                "            font-size: 24px;\n" +
                "            margin: 0;\n" +
                "        }\n" +
                "        .content {\n" +
                "            color: #333333;\n" +
                "            font-size: 16px;\n" +
                "            line-height: 1.7;\n" +
                "        }\n" +
                "        .content strong {\n" +
                "            color: #000;\n" +
                "        }\n" +
                "        .button {\n" +
                "            display: inline-block;\n" +
                "            padding: 10px 20px;\n" +
                "            margin-top: 20px;\n" +
                "            background-color: #0061D2;\n" +
                "            color: white;\n" +
                "            text-decoration: none;\n" +
                "            border-radius: 5px;\n" +
                "            font-weight: bold;\n" +
                "        }\n" +
                "        .footer {\n" +
                "            margin-top: 30px;\n" +
                "            text-align: center;\n" +
                "            font-size: 13px;\n" +
                "            color: #888888;\n" +
                "        }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"email-container\">\n" +
                "        <div class=\"header\">\n" +
                "            <h1>Welcome to National Banking, " + username + "!</h1>\n" +
                "        </div>\n" +
                "        <div class=\"content\">\n" +
                "            <p>Your account has been successfully created. Below are your login credentials:</p>\n" +
                "            <p>\n" +
                "                <strong>Account Number:</strong> " + accountNumber + "<br>\n" +
                "                <strong>Username:</strong> " + username + "<br>\n" +
                "                <strong>Password:</strong> " + password + "<br>\n" +
                "            </p>\n" +
                "            <p>For your security, please log in and change your password as soon as possible.</p>\n" +
                "            <p>\n" +
                "                <a href=\"http://localhost:8080/national-banking-system/index.jsp\" class=\"button\">Login to Your Account</a>\n" +
                "            </p>\n" +
                "            <p>Thank you for choosing National Banking. We’re excited to have you on board!</p>\n" +
                "        </div>\n" +
                "        <div class=\"footer\">\n" +
                "            &copy; 2025 National Banking System. All rights reserved.\n" +
                "        </div>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>";

        message.setContent(htmlContent, "text/html; charset=UTF-8");
    }
}