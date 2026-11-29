
package ecole;

public class main {

    public static void main(String[] args) {

        etudiant e1 = new etudiant(
            "Ali", "Ahmed", "ali@gmail.com", "E001");

        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e1.ajouterNote(13);

        etudiant e2 = new etudiant(
            "Sami", "Mohamed", "sami@gmail.com", "E002");

        e2.ajouterNote(12);
        e2.ajouterNote(14);

        enseignant p1 = new enseignant(
            "Karim", "Ben Ali", "karim@gmail.com",
            "Informatique", 20);

        enseignant p2 = new enseignant(
            "Nour", "Trabelsi", "nour@gmail.com",
            "Mathematiques", 18);

        personne[] personnes = {e1, e2, p1, p2};

        for (personne p : personnes) {
            System.out.println("----------------------");
            p.afficherInfos();
        }
    }
}
