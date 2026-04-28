package MVC.model;

import MVC.model.entity.Commande;
import java.util.ArrayList;

public interface DataAccessCommandes {
    int addCommande(Commande commande);

    boolean updateCommande(Commande commande);

    boolean deleteCommande(int numCommande);

    boolean deleteCommande(Commande commande);

    Commande getCommandeById(int numCommande);

    ArrayList<Commande> getList();
}
