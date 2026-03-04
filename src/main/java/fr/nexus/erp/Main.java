package fr.nexus.erp;

public class Main {
    public static void main(String[] args) {
        // 1. Validation sécurité
        if (SystemBoot.checkAccess(6)) {
            // 2. Affichage étapes
            SystemBoot.showSteps();
            // 3. Lancement pipeline
            DataEngine.runPipeline();
            System.out.println("Terminé avec succès !");
        }
    }
}