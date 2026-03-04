package fr.nexus.erp;

public class SystemBoot {
    // Vérifie les droits (Phase 4)
    public static boolean checkAccess(int level) {
        if (level >= 5) {
            System.out.println("Accès autorisé.");
            return true;
        }
        System.out.println("Accès refusé : niveau trop bas.");
        return false;
    }

    // Affiche les étapes (Phase 4)
    public static void showSteps() {
        String[] steps = {"Initialisation", "Connexion DB", "Nettoyage", "Export"};
        for (String s : steps) {
            System.out.println("Action : " + s);
        }
    }
}