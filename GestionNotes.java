import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GestionNotes {

    public static void trier(
            ArrayList<Etudiant> liste) {

        Collections.sort(
                liste,
                new Comparator<Etudiant>() {

                    public int compare(
                            Etudiant e1,
                            Etudiant e2) {

                        return Double.compare(
                                e2.getMoyenne(),
                                e1.getMoyenne());
                    }
                });
    }

    public static void afficher(
            ArrayList<Etudiant> liste) {

        for(int i=0;i<liste.size();i++) {

            System.out.println(
                    (i+1)+" - "
                            +liste.get(i));
        }
    }
}
