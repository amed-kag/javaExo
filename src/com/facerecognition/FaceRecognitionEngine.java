package com.facerecognition;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

// Cette classe contient la logique métier: enrôlement et reconnaissance faciale.
public class FaceRecognitionEngine {
    // Cette liste joue le rôle de base de données en mémoire pour les profils.
    private final List<FaceProfile> registeredProfiles = new ArrayList<>();

    // Cette méthode enregistre un nouveau profil facial dans la base interne.
    public void registerProfile(FaceProfile profile) {
        // On ajoute le profil reçu dans la collection.
        registeredProfiles.add(profile);
    }

    // Cette méthode tente de reconnaître une personne à partir d'un embedding observé.
    public Optional<RecognitionResult> recognize(double[] probeEmbedding, double threshold) {
        // On transforme chaque profil en score de similarité avec l'embedding d'entrée.
        Optional<RecognitionResult> bestResult = registeredProfiles.stream()
                .map(profile -> {
                    // On calcule la similarité cosinus entre la sonde et le profil.
                    double similarity = cosineSimilarity(probeEmbedding, profile.getEmbedding());
                    // On encapsule le résultat dans un objet dédié.
                    return new RecognitionResult(profile, similarity);
                })
                // On garde le résultat avec le meilleur score de similarité.
                .max(Comparator.comparingDouble(RecognitionResult::similarity));

        // Si on a un candidat mais en dessous du seuil, on retourne "non reconnu".
        if (bestResult.isPresent() && bestResult.get().similarity() < threshold) {
            // Optional.empty signifie que personne n'est reconnu.
            return Optional.empty();
        }

        // Sinon on renvoie le meilleur candidat (ou vide s'il n'y a aucun profil).
        return bestResult;
    }

    // Cette méthode calcule la similarité cosinus entre deux vecteurs de même taille.
    private double cosineSimilarity(double[] left, double[] right) {
        // Cette variable stocke le produit scalaire des deux vecteurs.
        double dotProduct = 0.0;
        // Cette variable stocke la norme carrée du premier vecteur.
        double leftNormSquared = 0.0;
        // Cette variable stocke la norme carrée du second vecteur.
        double rightNormSquared = 0.0;

        // On choisit la taille minimale pour éviter un dépassement d'indice.
        int size = Math.min(left.length, right.length);

        // On parcourt toutes les dimensions communes.
        for (int i = 0; i < size; i++) {
            // On multiplie composante par composante pour le produit scalaire.
            dotProduct += left[i] * right[i];
            // On accumule le carré de la composante du premier vecteur.
            leftNormSquared += left[i] * left[i];
            // On accumule le carré de la composante du second vecteur.
            rightNormSquared += right[i] * right[i];
        }

        // On calcule le dénominateur de la formule du cosinus.
        double denominator = Math.sqrt(leftNormSquared) * Math.sqrt(rightNormSquared);

        // Si le dénominateur vaut zéro, la similarité n'est pas définie.
        if (denominator == 0.0) {
            // On retourne 0 pour signifier "pas de similarité exploitable".
            return 0.0;
        }

        // On retourne le cosinus, compris en théorie entre -1 et 1.
        return dotProduct / denominator;
    }

    // Ce record contient le résultat de la reconnaissance (profil + score).
    public record RecognitionResult(FaceProfile profile, double similarity) {
    }
}
