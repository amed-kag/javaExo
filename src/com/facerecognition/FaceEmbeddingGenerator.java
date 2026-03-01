package com.facerecognition;

import java.util.Random;

// Cette classe simule la création d'un embedding facial à partir d'une "image".
public class FaceEmbeddingGenerator {
    // Cette constante fixe la taille du vecteur, comme dans un vrai pipeline IA.
    private static final int EMBEDDING_SIZE = 16;

    // Cette méthode fabrique un embedding déterministe à partir d'un identifiant d'image.
    public double[] generateFromImageId(String imageId) {
        // On crée un générateur pseudo-aléatoire basé sur le hash pour garder la reproductibilité.
        Random random = new Random(imageId.hashCode());
        // On alloue le tableau qui contiendra les composantes du vecteur facial.
        double[] embedding = new double[EMBEDDING_SIZE];

        // On remplit chaque case du tableau avec une valeur dans l'intervalle [-1, 1].
        for (int i = 0; i < embedding.length; i++) {
            // random.nextDouble() donne [0,1[, on transforme vers [-1,1].
            embedding[i] = (random.nextDouble() * 2.0) - 1.0;
        }

        // On normalise le vecteur pour stabiliser la comparaison par cosinus.
        normalizeInPlace(embedding);
        // On retourne le vecteur final prêt à être enregistré ou comparé.
        return embedding;
    }

    // Cette méthode normalise un vecteur directement dans le tableau reçu.
    private void normalizeInPlace(double[] vector) {
        // Cette variable accumule la somme des carrés pour calculer la norme L2.
        double sumSquares = 0.0;

        // On parcourt toutes les valeurs du vecteur.
        for (double value : vector) {
            // On ajoute le carré de chaque valeur à la somme.
            sumSquares += value * value;
        }

        // On calcule la racine carrée de la somme pour obtenir la norme du vecteur.
        double norm = Math.sqrt(sumSquares);

        // On évite une division par zéro si jamais le vecteur est nul.
        if (norm == 0.0) {
            // On quitte la méthode sans modifier le vecteur.
            return;
        }

        // On divise chaque composante par la norme pour obtenir un vecteur unitaire.
        for (int i = 0; i < vector.length; i++) {
            // Chaque composante est mise à l'échelle.
            vector[i] = vector[i] / norm;
        }
    }
}
