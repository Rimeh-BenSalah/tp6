package tp6;

public class TestBibliothèque {
    public static void main(String[] args) {
        Bibliotheque b = new Bibliotheque(10);

        Documents d1 = new Documents("titre1", 1, 120);
        Articles a1 = new Articles("titre", 2, 15, "Rimeh");
        Livres l1 = new Livres("titre2", 3, 300, "paul", "tom");
        Periodiques p1 = new Periodiques("titre4", 4, 45, "sujet");
        b.Ajout_doc(d1);
        b.Ajout_doc(a1);
        b.Ajout_doc(l1);
        b.Ajout_doc(p1);
        b.Inventaire_doc();
        System.out.println("\n--- Liste des Livres ---");
        b.liste_livre().Inventaire_doc();

        System.out.println("\n--- Liste des Articles ---");
        b.liste_article().Inventaire_doc();

        System.out.println("\n--- Liste des Périodiques ---");
        b.liste_periodique().Inventaire_doc();

        System.out.println("\n--- Suppression du document numéro 2 ---");
        b.Supprim_doc(2);
        b.Inventaire_doc();
    }
}
