package decorator;

import chiffrement.Chiffreur;
import notification.Notification;

public class ChiffrementDecorator extends NotificationDecorator {
    private final Chiffreur chiffreur;

    public ChiffrementDecorator(Notification notif, Chiffreur chiffreur) {
        super(notif);
        this.chiffreur = chiffreur;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {
        return super.envoyer(chiffreur.chiffrer(message), destinataire);
    }
}