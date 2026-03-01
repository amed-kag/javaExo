# Projet Java - Démarrage Reconnaissance Faciale

Ce dépôt contient une **base 100% Java** pour démarrer un projet de reconnaissance faciale.

## Lancer la démo

```bash
javac src/com/facerecognition/*.java
java -cp src com.facerecognition.FaceRecognitionApp
```

## Structure

- `FaceProfile` : modèle d'une personne enregistrée.
- `FaceEmbeddingGenerator` : simulation d'un générateur d'embeddings.
- `FaceRecognitionEngine` : logique de comparaison et de décision.
- `FaceRecognitionApp` : scénario de test exécutable.

> Remarque : cette version est une **simulation pédagogique** (pas de vrai traitement d'image). Elle sert à poser une architecture claire avant d'intégrer OpenCV/ONNX/TensorFlow Java si besoin.
