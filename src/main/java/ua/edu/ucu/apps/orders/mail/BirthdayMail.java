package ua.edu.ucu.apps.orders.mail;

/** Strategy for a birthday letter. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Happy birthday from the whole flower shop! "
                + "Your next bouquet is 10% off this week.";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
