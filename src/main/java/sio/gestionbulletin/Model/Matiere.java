package sio.gestionbulletin.Model;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class Matiere
{
    private int numeroMatiere;
    private String nomMatiere;
    private ArrayList<Devoir> lesDevoirs;

    public Matiere(int numeroMatiere, String nomMatiere) {
        this.numeroMatiere = numeroMatiere;
        this.nomMatiere = nomMatiere;
        this.lesDevoirs = new ArrayList<>();
    }

    public int getNumeroMatiere() {
        return numeroMatiere;
    }

    public String getNomMatiere() {
        return nomMatiere;
    }

    public ArrayList<Devoir> getLesDevoirs() {
        return lesDevoirs;
    }

    public void ajouterDevoir(Devoir unDevoir)
    {
        lesDevoirs.add(unDevoir);
    }

    public String calculerMoyenneMatiere()
    {



        return "13";
    }
}
