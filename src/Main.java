import DAO.CompteDAO;
import DAO.ProprietaireDAO;
import model.Compte;
import model.Proprietaire;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ProprietaireDAO pDAO = new ProprietaireDAO();
    CompteDAO cDAO = new CompteDAO();

//    ArrayList<Compte> comptes = cDAO.getComptes();
//    for (Compte c : comptes) {
//        System.out.println(c);
//    }
//    Compte c =new Compte("002",1000,3);
//    cDAO.ajouter(c);

//    Compte c = cDAO.rechercherCompte("003");
//    System.out.println(c);
//
//    if (c != null) {
//        c.setSold(1000.0);
//        cDAO.modifier(c);
//        System.out.println(cDAO.rechercherCompte("003"));
//    }

    Compte c = cDAO.rechercherCompte("003");
    if (c != null) {
        cDAO.supprimer(c);
    }
//   ArrayList<Compte> comptes = cDAO.getComptesParProprietaire(3);
//for (Compte c : comptes) {
//    System.out.println(c);

////    modifier //
//   Proprietaire P= pDAO.rechercherproprietaire(3);
//    P.setAdress("keur ndiaye lo");
//    pDAO.modifier(P);
//    // suprimer //
//   Proprietaire p = pDAO.rechercherproprietaire(1);
//        if (P!=null) {
//    pDAO.suprimer(P);
//    }
////    create //
//    Proprietaire p =new Proprietaire("Faye","khady","mbao");
//    pDAO.ajouter(P);
////rechercher //
//    Proprietaire p =pDAO.rechercherproprietaire(1);
//    if (P!=null){
//        System.out.println(P);
//    }
////    LISTER //
//   ArrayList<Proprietaire>proprietaires=pDAO.getproprietaires();
//   for (Proprietaire p: proprietaires){
//       System.out.println(p);
//
//}
    }

