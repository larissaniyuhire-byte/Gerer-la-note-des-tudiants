// creation de la classe Etudiant

import java.util.ArrayList;

public class Etudiant {

    // Attributs privés
    private int code;
    private String nom;
    private String prenom;
    private ArrayList<Double> notes;
    private double moyenne;
    private static int compteur = 20261000; // Pour l'auto incrémentation

    // Constructeur
    public Etudiant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.notes = new ArrayList<>();
        this.moyenne = 0.0;
        this.code = ++compteur; // Incrémente à chaque création
    }
    // Methode d'acces
    public int getCode(){ return code; }
    public String getNom() {
        return nom;
    }
    public String getPrenom() {
        return prenom;
    }
    public double getMoyenne() {
        return moyenne;
    }
    public ArrayList<Double> getNotes() {
        return notes;
    }

    public void setNom (String nom) { this.nom = nom; }
    public void setPrenom (String prenom) { this.prenom = prenom; }
    public void setMoyenne (double moyenne) { this.moyenne = moyenne; }

    // Ajouter une note
    public void ajouterNote(double note) { notes.add(note); }

    // Calculer la moyenne
    public void calculerMoyenne() { double somme = 0;
        for (double note : notes) {
            somme += note; }

        if (notes.size() > 0) {
            moyenne = somme / notes.size(); }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Etudiant)) return false;
        Etudiant e = (Etudiant) obj;
        return code == e.code && nom.equals(e.nom) && prenom.equals(e.prenom) && moyenne == e.moyenne; }

    @Override
    public String toString() {
        return "Code: " + code + ", Nom: " + nom + ", Prenom: " + prenom + ", Moyenne: " + moyenne; }
}


