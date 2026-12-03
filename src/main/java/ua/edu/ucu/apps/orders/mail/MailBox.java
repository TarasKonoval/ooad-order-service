package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.List;

/** Collects what has to be sent; sendAll() writes each letter with its strategy and sends it. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final List<MailInfo> infos = new ArrayList<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = templates;
        this.sender = sender;
    }

    public void addMailInfo(MailInfo info) {
        infos.add(info);
    }

    public int size() {
        return infos.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        int sent = 0;
        while (!infos.isEmpty()) {
            // remove before sending, so a letter is never sent twice even if a later one fails
            MailInfo info = infos.remove(0);
            sender.send(templates.create(info));
            sent++;
        }
        return sent;
    }
}
