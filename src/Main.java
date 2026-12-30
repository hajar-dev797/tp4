import chiffrement.Base64Chiffreur;
import decorator.ChiffrementDecorator;
import decorator.RetryDecorator;
import notification.EmailNotification;
import notification.Notification;

public class Main {
    public static void main(String[] args) {
        // 1. La base : envoi d'un email
        Notification email = new EmailNotification();

        // 2. Ajouter le retry (3 tentatives au maximum)
        Notification avecRetry = new RetryDecorator(email, 3);

        // 3. Ajouter le chiffrement
        Notification notification =
                new ChiffrementDecorator(avecRetry, new Base64Chiffreur());

        // Envoyer le message
        notification.envoyer("Votre commande est prête", "client@example.com");
    }
}