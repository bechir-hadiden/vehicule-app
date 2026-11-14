package com.example.projetSI.projetSI.service.isp;

/**
 * ISP : Contrat dedie uniquement a l'envoi de notifications.
 */
public interface INotificationService {
    void envoyerNotification(String destinataire, String message);
}
