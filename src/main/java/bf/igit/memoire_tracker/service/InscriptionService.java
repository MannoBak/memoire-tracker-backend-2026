package bf.igit.memoire_tracker.service;

import bf.igit.memoire_tracker.dto.request.InscriptionRequest;
import bf.igit.memoire_tracker.dto.response.InscriptionResponse;
import bf.igit.memoire_tracker.entity.Inscription;
import bf.igit.memoire_tracker.exception.ResourceNotFoundException;
import bf.igit.memoire_tracker.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InscriptionService {

    private final InscriptionRepository inscriptionRepository;
    private final EtudiantRepository etudiantRepository;
    private final NiveauRepository niveauRepository;

    public List<InscriptionResponse> findAll() {
        return inscriptionRepository.findAll()
                .stream().map(InscriptionResponse::from).collect(Collectors.toList());
    }

    public List<InscriptionResponse> findByEtudiant(Long etudiantId) {
        return inscriptionRepository.findByEtudiantId(etudiantId)
                .stream().map(InscriptionResponse::from).collect(Collectors.toList());
    }

    public InscriptionResponse findActive(Long etudiantId) {
        return InscriptionResponse.from(
                inscriptionRepository.findByEtudiantIdAndStatut(
                                etudiantId, Inscription.Statut.ACTIVE)
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Aucune inscription active pour cet étudiant"))
        );
    }

    public InscriptionResponse inscrire(InscriptionRequest req) {

        // 1. Vérifier doublon exact (même étudiant, même niveau, même année)
        if (inscriptionRepository.existsByEtudiantIdAndNiveauIdAndAnneeAcademique(
                req.getEtudiantId(), req.getNiveauId(), req.getAnneeAcademique()))
            throw new RuntimeException(
                    "Inscription déjà existante pour ce niveau et cette année académique");

        // 2. Vérifier si l'étudiant a déjà une inscription ACTIVE pour la MÊME année
        Optional<Inscription> activeInscription = inscriptionRepository
                .findByEtudiantIdAndStatut(req.getEtudiantId(), Inscription.Statut.ACTIVE);

        if (activeInscription.isPresent()) {
            String anneeActive = activeInscription.get().getAnneeAcademique();

            if (anneeActive.equals(req.getAnneeAcademique())) {
                // Même année → refuser, l'étudiant est déjà inscrit cette année
                throw new RuntimeException(
                        "L'étudiant est déjà inscrit pour l'année académique " +
                                req.getAnneeAcademique() +
                                ". Une réinscription n'est possible que pour une nouvelle année."
                );
            } else {
                // Nouvelle année → on termine l'inscription précédente
                activeInscription.get().setStatut(Inscription.Statut.TERMINEE);
                inscriptionRepository.save(activeInscription.get());
            }
        }

        // 3. Créer la nouvelle inscription
        Inscription ins = new Inscription();
        ins.setEtudiant(etudiantRepository.findById(req.getEtudiantId())
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable")));
        ins.setNiveau(niveauRepository.findById(req.getNiveauId())
                .orElseThrow(() -> new ResourceNotFoundException("Niveau introuvable")));
        ins.setAnneeAcademique(req.getAnneeAcademique());
        ins.setDateInscription(LocalDate.now());
        ins.setStatut(Inscription.Statut.ACTIVE);

        return InscriptionResponse.from(inscriptionRepository.save(ins));
    }

    public InscriptionResponse suspendre(Long id) {
        Inscription ins = getOrThrow(id);
        ins.setStatut(Inscription.Statut.SUSPENDUE);
        return InscriptionResponse.from(inscriptionRepository.save(ins));
    }

    public void delete(Long id) {
        inscriptionRepository.deleteById(id);
    }

    public Inscription getOrThrow(Long id) {
        return inscriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inscription introuvable : " + id));
    }

    public InscriptionResponse annuler(Long id) {
        Inscription ins = getOrThrow(id);
        if (ins.getStatut() == Inscription.Statut.TERMINEE)
            throw new RuntimeException("Impossible d'annuler une inscription terminée");
        ins.setStatut(Inscription.Statut.ANNULEE);
        return InscriptionResponse.from(inscriptionRepository.save(ins));
    }

    public InscriptionResponse modifier(Long id, InscriptionRequest req) {
        Inscription ins = getOrThrow(id);

        // Vérifier doublon si le niveau ou l'année change
        if (!ins.getNiveau().getId().equals(req.getNiveauId()) ||
                !ins.getAnneeAcademique().equals(req.getAnneeAcademique())) {

            if (inscriptionRepository.existsByEtudiantIdAndNiveauIdAndAnneeAcademique(
                    ins.getEtudiant().getId(), req.getNiveauId(), req.getAnneeAcademique()))
                throw new RuntimeException(
                        "Une inscription existe déjà pour ce niveau et cette année");
        }

        ins.setNiveau(niveauRepository.findById(req.getNiveauId())
                .orElseThrow(() -> new ResourceNotFoundException("Niveau introuvable")));
        ins.setAnneeAcademique(req.getAnneeAcademique());

        return InscriptionResponse.from(inscriptionRepository.save(ins));
    }
}