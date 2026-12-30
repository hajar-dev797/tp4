package decorator;

import notification.Notification;

public class RetryDecorator extends NotificationDecorator {
    private final int maxTentatives;

    public RetryDecorator(Notification notif, int maxTentatives) {
        super(notif);
        this.maxTentatives = maxTentatives;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {
        System.out.println("[RETRY] Nombre maximum de tentatives : " + maxTentatives);
        for (int i = 1; i <= maxTentatives; i++) {
            System.out.println("[RETRY] Tentative n°" + i);
            if (super.envoyer(message, destinataire)) {
                System.out.println("[RETRY] Envoi réussi");
                return true;
            }
        }
        System.out.println("[RETRY] Echec définitif");
        return false;
    }
}