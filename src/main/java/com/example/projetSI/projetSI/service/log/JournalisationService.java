package com.example.projetSI.projetSI.service.log;

public interface JournalisationService {
    void journaliser(String message);
    void journaliserErreur(String message, Throwable throwable);
}
