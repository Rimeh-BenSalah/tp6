package tp6;

public class Bibliotheque {
    private Documents[] listdoc;
    private int nbdocuments;
    private int capacite;

    public Bibliotheque(int capacite) {
        this.capacite = capacite;
        this.listdoc = new Documents[capacite];
        this.nbdocuments = 0;
    }

    public int getCapacite() {
        return capacite;
    }

    public int getNombre_document() {
        return nbdocuments;
    }

    public void Ajout_doc(Documents d) {
        if (nbdocuments >= capacite) {
            System.out.println("Bibliothèque pleine !");
            return;
        }
        if (nbdocuments == 0) {
            listdoc[0] = d;
            nbdocuments++;
            return;
        }
        int i = 0;
        while (i < nbdocuments && listdoc[i].numero < d.numero) {
            i++;
        }
        for (int j = nbdocuments; j > i; j--) {
            listdoc[j] = listdoc[j - 1];
        }
        listdoc[i] = d;
        nbdocuments++;
    }

    public void Supprim_doc(int num) {
        for (int i = 0; i < nbdocuments; i++) {
            if (listdoc[i].numero == num) {
                for (int j = i; j < nbdocuments - 1; j++) {
                    listdoc[j] = listdoc[j + 1];
                }
                listdoc[nbdocuments - 1] = null;
                nbdocuments--;
                System.out.println("Document supprimé avec succès.");
                return;
            }
        }
        System.out.println("Aucun document avec le numéro " + num + " trouvé.");
    }

    public void Inventaire_doc() {
        System.out.println("\n--- Inventaire de la Bibliothèque ---");
        for (int i = 0; i < nbdocuments; i++) {
            System.out.println(listdoc[i].toString());
        }
        System.out.println("--------------------------------------");
    }

    public Bibliotheque liste_livre() {
        Bibliotheque b1 = new Bibliotheque(capacite);
        for (int i = 0; i < nbdocuments; i++) {
            if (listdoc[i] instanceof Livres) {
                b1.Ajout_doc(listdoc[i]);
            }
        }
        return b1;
    }

    public Bibliotheque liste_article() {
        Bibliotheque b2 = new Bibliotheque(capacite);
        for (int i = 0; i < nbdocuments; i++) {
            if (listdoc[i] instanceof Articles) {
                b2.Ajout_doc(listdoc[i]);
            }
        }
        return b2;
    }

    public Bibliotheque liste_docsimples() {
        Bibliotheque b3 = new Bibliotheque(capacite);
        for (int i = 0; i < nbdocuments; i++) {
            if (!(listdoc[i] instanceof Documents)) {
                b3.Ajout_doc(listdoc[i]);
            }
        }
        return b3;
    }

    public Bibliotheque liste_periodique() {
        Bibliotheque b4 = new Bibliotheque(capacite);
        for (int i = 0; i < nbdocuments; i++) {
            if (listdoc[i] instanceof Periodiques) {
                b4.Ajout_doc(listdoc[i]);
            }
        }
        return b4;
    }
}
