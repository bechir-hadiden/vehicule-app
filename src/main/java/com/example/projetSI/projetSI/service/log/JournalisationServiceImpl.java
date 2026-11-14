package com.example.projetSI.projetSI.service.log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Centralisation de la journalisation (SRP)
 */
@Service
public class JournalisationServiceImpl implements JournalisationService {

    private static final Logger log = LoggerFactory.getLogger(JournalisationServiceImpl.class);

    @Override
    public void journaliser(String message) {
        log.info("[AUTOLOC JOURNALISATION] {}", message);
    }

    @Override
    public void journaliserErreur(String message, Throwable throwable) {
        log.error("[AUTOLOC ERREUR] {}", message, throwable);
    }
}
