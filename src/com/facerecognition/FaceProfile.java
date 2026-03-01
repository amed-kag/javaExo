package com.facerecognition;

import java.util.Arrays;

// Cette classe représente le profil d'une personne enregistrée dans le système.
public class FaceProfile {
    // Cet attribut stocke un identifiant unique pour la personne (ex: user001).
    private final String personId;
    // Cet attribut stocke le nom lisible de la personne.
    private final String displayName;
    // Cet attribut stocke le vecteur numérique représentant le visage (embedding).
    private final double[] embedding;

    // Ce constructeur reçoit les informations du profil et les conserve de façon immuable.
    public FaceProfile(String personId, String displayName, double[] embedding) {
        // On assigne l'identifiant à l'attribut interne.
        this.personId = personId;
        // On assigne le nom d'affichage à l'attribut interne.
        this.displayName = displayName;
        // On clone le tableau pour éviter qu'il soit modifié depuis l'extérieur.
        this.embedding = embedding.clone();
    }

    // Cette méthode retourne l'identifiant technique de la personne.
    public String getPersonId() {
        // On renvoie simplement la valeur de personId.
        return personId;
    }

    // Cette méthode retourne le nom affichable de la personne.
    public String getDisplayName() {
        // On renvoie simplement la valeur de displayName.
        return displayName;
    }

    // Cette méthode retourne une copie défensive de l'embedding facial.
    public double[] getEmbedding() {
        // On renvoie un clone pour protéger l'état interne de l'objet.
        return embedding.clone();
    }

    // Cette méthode fournit un affichage texte utile pour le débogage.
    @Override
    public String toString() {
        // On construit une chaîne contenant les champs importants du profil.
        return "FaceProfile{" +
                "personId='" + personId + '\'' +
                ", displayName='" + displayName + '\'' +
                ", embedding=" + Arrays.toString(embedding) +
                '}';
    }
}
