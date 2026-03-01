package com.facerecognition;

import java.util.Optional;

// Cette classe contient le point d'entrée principal de l'application Java.
public class FaceRecognitionApp {
    // Cette méthode main est exécutée au lancement du programme.
    public static void main(String[] args) {
        // On crée le générateur d'embeddings (simulation de l'étape IA).
        FaceEmbeddingGenerator embeddingGenerator = new FaceEmbeddingGenerator();
        // On crée le moteur de reconnaissance pour gérer les profils et les comparaisons.
        FaceRecognitionEngine recognitionEngine = new FaceRecognitionEngine();

        // On génère l'embedding de la première personne à partir d'un identifiant d'image.
        double[] aliceEmbedding = embeddingGenerator.generateFromImageId("image_alice_001");
        // On construit le profil d'Alice avec son id, son nom et son embedding.
        FaceProfile aliceProfile = new FaceProfile("user001", "Alice", aliceEmbedding);
        // On enregistre le profil d'Alice dans le moteur.
        recognitionEngine.registerProfile(aliceProfile);

        // On génère l'embedding de la seconde personne à partir d'un autre identifiant.
        double[] bobEmbedding = embeddingGenerator.generateFromImageId("image_bob_001");
        // On construit le profil de Bob.
        FaceProfile bobProfile = new FaceProfile("user002", "Bob", bobEmbedding);
        // On enregistre le profil de Bob dans le moteur.
        recognitionEngine.registerProfile(bobProfile);

        // On simule une image de test (sonde) supposée proche d'Alice.
        double[] probeEmbedding = embeddingGenerator.generateFromImageId("image_alice_001");
        // On fixe un seuil de décision: au-dessus, on considère que la personne est reconnue.
        double threshold = 0.70;

        // On lance la reconnaissance avec l'embedding sonde et le seuil choisi.
        Optional<FaceRecognitionEngine.RecognitionResult> result = recognitionEngine.recognize(probeEmbedding, threshold);

        // Si un résultat est présent, on affiche la personne reconnue et son score.
        if (result.isPresent()) {
            // On récupère le contenu de l'Optional.
            FaceRecognitionEngine.RecognitionResult recognitionResult = result.get();
            // On affiche le nom reconnu.
            System.out.println("Personne reconnue : " + recognitionResult.profile().getDisplayName());
            // On affiche le score de similarité formaté à 4 décimales.
            System.out.printf("Score de similarité : %.4f%n", recognitionResult.similarity());
        } else {
            // Sinon, on informe qu'aucune personne n'a été reconnue.
            System.out.println("Aucune correspondance fiable trouvée.");
        }
    }
}
