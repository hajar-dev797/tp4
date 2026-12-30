package notification;

public class EmailNotification implements Notification {
    @Override
    public boolean envoyer(String message, String destinataire) {
        System.out.println("[EMAIL] A : " + destinataire + " | Message : " + message);
        if (Math.random() < 0.05) {
            System.out.println("[EMAIL] Erreur: Serveur SMTP indisponible");
            return false;
        }
        return true;
    }

    @Override
    public String getCanal() {
        return "EMAIL";
    }
}