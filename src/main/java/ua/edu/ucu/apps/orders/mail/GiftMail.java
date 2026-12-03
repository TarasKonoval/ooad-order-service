package ua.edu.ucu.apps.orders.mail;

/** Strategy for a gift letter: chocolates for clients under 18, wine for adults. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < MailTemplate.ADULT_AGE ? "a box of chocolates" : "a bottle of wine";
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Thank you for being with us! Your next order comes with " + gift + ".";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
