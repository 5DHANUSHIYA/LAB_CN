public class SMTPClient {
    public static void main(String[] args) {
        System.out.println("220 mailserver.com Simple Mail Transfer Service Ready");
        System.out.println("HELO client.com");
        System.out.println("250 mailserver.com Hello client.com");
        System.out.println("MAIL FROM:<sender@mail.com>");
        System.out.println("250 OK");
        System.out.println("RCPT TO:<receiver@mail.com>");
        System.out.println("250 OK");
        System.out.println("DATA");
        System.out.println("354 Start mail input; end with <CRLF>.<CRLF>");
        System.out.println("Subject: Test Mail");
        System.out.println("Hello, this is a test email.");
        System.out.println(".");
        System.out.println("250 OK Message accepted for delivery");
        System.out.println("QUIT");
        System.out.println("221 mailserver.com Service closing transmission channel");
    }
}
