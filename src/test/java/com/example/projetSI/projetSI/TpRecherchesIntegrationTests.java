package com.example.projetSI.projetSI;

import com.example.projetSI.projetSI.domain.*;
import com.example.projetSI.projetSI.repository.*;
import com.example.projetSI.projetSI.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class TpRecherchesIntegrationTests {

    @Autowired
    private IVehiculeService vehiculeService;

    @Autowired
    private IAgenceService agenceService;

    @Autowired
    private IReservationService reservationService;

    @Autowired
    private IMaintenanceService maintenanceService;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Autowired
    private IEquipementService equipementService;

    @Autowired
    private IEmployeService employeService;

    @Autowired
    private IContratService contratService;

    @Autowired
    private IPaiementService paiementService;

    private Agence agenceTunis;
    private Agence agenceSousse;
    private Client client1;
    private Client client2;

    @BeforeEach
    void setUp() {
        vehiculeRepository.deleteAll();

        agenceTunis = agenceService.addAgence(new Agence(null, "Agence Tunis Centre", "Tunis", "Av Habib Bourguiba", "71000111", null, null));
        agenceSousse = agenceService.addAgence(new Agence(null, "Agence Sousse Nord", "Sousse", "Route Touristique", "73000222", null, null));

        Vehicule v1 = new Vehicule(null, "100-TN-0001", "Toyota", "Yaris", CategorieVehicule.CITADINE, new BigDecimal("45.00"), StatutVehicule.DISPONIBLE, agenceTunis, null, null, null);
        Vehicule v2 = new Vehicule(null, "100-TN-0002", "Toyota", "Rav4", CategorieVehicule.SUV, new BigDecimal("150.00"), StatutVehicule.DISPONIBLE, agenceTunis, null, null, null);
        Vehicule v3 = new Vehicule(null, "100-TN-0003", "BMW", "Serie 3", CategorieVehicule.BERLINE, new BigDecimal("220.00"), StatutVehicule.LOUE, agenceSousse, null, null, null);
        Vehicule v4 = new Vehicule(null, "100-TN-0004", "Peugeot", "Partner", CategorieVehicule.UTILITAIRE, new BigDecimal("80.00"), StatutVehicule.DISPONIBLE, agenceSousse, null, null, null);

        vehiculeService.addVehicule(v1);
        vehiculeService.addVehicule(v2);
        vehiculeService.addVehicule(v3);
        vehiculeService.addVehicule(v4);

        client1 = clientRepository.save(new Client(null, "Ben Ali", "Sami", "sami@test.tn", "20111222", "PERM-01", LocalDate.of(2026, 1, 10), null));
        client2 = clientRepository.save(new Client(null, "Trabelsi", "Amira", "amira@test.tn", "20333444", "PERM-02", LocalDate.of(2026, 2, 15), null));

        reservationService.addReservation(new Reservation(null, LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 15), StatutReservation.CONFIRMEE, client1, v1, null));
        reservationService.addReservation(new Reservation(null, LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 5), StatutReservation.TERMINEE, client1, v2, null));
        reservationService.addReservation(new Reservation(null, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 25), StatutReservation.EN_ATTENTE, client2, v3, null));

        maintenanceService.addMaintenance(new Maintenance(null, LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 10), "Vidange", v1));
        maintenanceService.addMaintenance(new Maintenance(null, LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 15), "Freins", v2));
    }

    @Test
    void testTp1DerivedQueries() {
        // Scénario 1 : marque précise
        assertEquals(2, vehiculeService.findByMarque("Toyota").size());

        // Scénario 2 : catégorie donnée
        assertEquals(1, vehiculeService.findByCategorie(CategorieVehicule.SUV).size());

        // Scénario 3 : statut DISPONIBLE
        assertEquals(3, vehiculeService.findVehiculesDisponibles().size());

        // Scénario 4 : agences dans une ville
        assertEquals(1, agenceService.findByVille("Tunis").size());

        // Scénario 5 : marque contient une chaîne
        assertEquals(2, vehiculeService.findByMarqueContaining("oyot").size());

        // Scénario 6 : modèle commence par une chaîne
        assertEquals(1, vehiculeService.findByModeleStartingWith("Yar").size());

        // Scénario 7 : nom agence se termine par une chaîne
        assertEquals(1, agenceService.findByNomEndingWith("Centre").size());

        // Scénario 8 : tarif > 100
        assertEquals(2, vehiculeService.findByTarifJournalierGreaterThan(new BigDecimal("100")).size());

        // Scénario 9 : tarif < 50
        assertEquals(1, vehiculeService.findByTarifJournalierLessThan(new BigDecimal("50")).size());

        // Scénario 10 : tarif >= 80
        assertEquals(3, vehiculeService.findByTarifJournalierGreaterThanEqual(new BigDecimal("80")).size());

        // Scénario 11 : marque donnée ET DISPONIBLE
        assertEquals(2, vehiculeService.findByMarqueAndStatutDisponible("Toyota").size());

        // Scénario 12 : SUV ou BERLINE
        assertEquals(2, vehiculeService.findVehiculesSuvOuBerline().size());

        // Scénario 13 : marque donnée ET tarif < 100
        assertEquals(1, vehiculeService.findByMarqueAndTarifInferieur("Toyota", new BigDecimal("100")).size());

        // Scénario 14 : réservations dateDebut après 2026-12-01
        assertEquals(2, reservationService.findByDateDebutAfter(LocalDate.of(2026, 12, 1)).size());

        // Scénario 15 : réservations dateFin avant 2026-12-01
        assertEquals(1, reservationService.findByDateFinBefore(LocalDate.of(2026, 12, 1)).size());

        // Scénario 16 : maintenances dateFin entre 2026-10-01 et 2026-10-31
        assertEquals(1, maintenanceService.findByDateFinBetween(LocalDate.of(2026, 10, 1), LocalDate.of(2026, 10, 31)).size());

        // Scénario 17 : disponibles triés par tarif croissant
        List<Vehicule> asc = vehiculeService.findVehiculesDisponiblesOrderByTarifAsc();
        assertEquals(3, asc.size());
        assertTrue(asc.get(0).getTarifJournalier().compareTo(asc.get(1).getTarifJournalier()) <= 0);
        assertTrue(asc.get(1).getTarifJournalier().compareTo(asc.get(2).getTarifJournalier()) <= 0);

        // Scénario 18 : tous triés par tarif décroissant
        List<Vehicule> desc = vehiculeService.findAllOrderByTarifDesc();
        assertEquals(4, desc.size());
        assertTrue(desc.get(0).getTarifJournalier().compareTo(desc.get(1).getTarifJournalier()) >= 0);
    }

    @Test
    void testTp2JpqlQueries() {
        // getVehiculesByAgence
        assertEquals(2, vehiculeService.getVehiculesByAgence(agenceTunis.getIdAgence()).size());

        // getReservationsByClient
        assertEquals(2, reservationService.getReservationsByClient(client1.getIdClient()).size());

        // countVehiculesByAgence
        List<Object[]> countVeh = vehiculeService.countVehiculesByAgence();
        assertFalse(countVeh.isEmpty());

        // countReservationsByClient
        List<Object[]> countRes = reservationService.countReservationsByClient();
        assertFalse(countRes.isEmpty());
    }

    @Test
    void testAffectationEtDesaffectation() {
        // 1. Vehicule <-> Agence
        Vehicule v = vehiculeService.addVehicule(new Vehicule(null, "100-TN-9000", "Ford", "Fiesta", CategorieVehicule.CITADINE, new BigDecimal("70.00"), StatutVehicule.DISPONIBLE, null, new java.util.ArrayList<>(), new java.util.ArrayList<>(), new java.util.ArrayList<>()));
        v = vehiculeService.affecterVehiculeAAgence(v.getIdVehicule(), agenceTunis.getIdAgence());
        assertNotNull(v.getAgence());
        assertEquals(agenceTunis.getIdAgence(), v.getAgence().getIdAgence());

        v = vehiculeService.desaffecterVehiculeDeAgence(v.getIdVehicule());
        assertNull(v.getAgence());

        // 2. Vehicule <-> Equipement (ManyToMany)
        Equipement eq = equipementService.addEquipement(new Equipement(null, "GPS", new java.util.ArrayList<>()));
        v = vehiculeService.affecterEquipementAVehicule(v.getIdVehicule(), eq.getIdEquipement());
        assertEquals(1, v.getEquipements().size());

        v = vehiculeService.desaffecterEquipementDeVehicule(v.getIdVehicule(), eq.getIdEquipement());
        assertTrue(v.getEquipements().isEmpty());

        // 3. Employe <-> Agence
        Employe emp = employeService.addEmploye(new Employe(null, "Khelifi", "Youssef", RoleEmploye.AGENT, null));
        emp = employeService.affecterEmployeAAgence(emp.getIdEmploye(), agenceSousse.getIdAgence());
        assertEquals(agenceSousse.getIdAgence(), emp.getAgence().getIdAgence());
        emp = employeService.desaffecterEmployeDeAgence(emp.getIdEmploye());
        assertNull(emp.getAgence());

        // 4. Reservation <-> Client & Vehicule
        Reservation res = reservationService.addReservation(new Reservation(null, LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 3), StatutReservation.EN_ATTENTE, null, null, null));
        res = reservationService.affecterReservationAClientEtVehicule(res.getIdReservation(), client1.getIdClient(), v.getIdVehicule());
        assertNotNull(res.getClient());
        assertNotNull(res.getVehicule());

        // 5. Contrat <-> Reservation (OneToOne)
        Contrat contrat = contratService.addContrat(new Contrat(null, LocalDate.of(2026, 12, 1), 140.0, true, null, new java.util.ArrayList<>()));
        contrat = contratService.affecterContratAReservation(contrat.getIdContrat(), res.getIdReservation());
        assertEquals(res.getIdReservation(), contrat.getReservation().getIdReservation());

        // 6. Paiement <-> Contrat
        Paiement paiement = paiementService.addPaiement(new Paiement(null, 140.0, LocalDate.of(2026, 12, 1), ModePaiement.CARTE, null));
        paiement = paiementService.affecterPaiementAContrat(paiement.getIdPaiement(), contrat.getIdContrat());
        assertEquals(contrat.getIdContrat(), paiement.getContrat().getIdContrat());
        paiement = paiementService.desaffecterPaiementDeContrat(paiement.getIdPaiement());
        assertNull(paiement.getContrat());

        contrat = contratService.desaffecterContratDeReservation(contrat.getIdContrat());
        assertNull(contrat.getReservation());

        res = reservationService.desaffecterReservation(res.getIdReservation());
        assertNull(res.getClient());
        assertNull(res.getVehicule());

        // 7. Maintenance <-> Vehicule
        Maintenance maint = maintenanceService.addMaintenance(new Maintenance(null, LocalDate.of(2026, 12, 5), LocalDate.of(2026, 12, 6), "Pneus", null));
        maint = maintenanceService.affecterMaintenanceAVehicule(maint.getIdMaintenance(), v.getIdVehicule());
        assertEquals(v.getIdVehicule(), maint.getVehicule().getIdVehicule());
        maint = maintenanceService.desaffecterMaintenanceDeVehicule(maint.getIdMaintenance());
        assertNull(maint.getVehicule());
    }
}
