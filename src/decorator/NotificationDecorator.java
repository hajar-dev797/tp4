package decorator;

import notification.Notification;

public abstract class NotificationDecorator implements Notification {
    protected final Notification notif;

    protected NotificationDecorator(Notification notif) {
        this.notif = notif;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {
        return notif.envoyer(message, destinataire);
    }

    @Override
    public String getCanal() {
        return notif.getCanal();
    }
}