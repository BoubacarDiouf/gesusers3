package service;

import java.util.ArrayList;
import beans.Utilisateur;
import dao.UtilisateurDao;

public class UserService {

    private UtilisateurDao dao;

    public UserService() {
        this.dao = new UtilisateurDao();
    }

    public UserService(UtilisateurDao dao) {
        this.dao = dao;
    }

    public Utilisateur ajouter(Utilisateur utilisateur) {
        Utilisateur user = dao.getByLogin(utilisateur.getLogin());

        if (user != null) {
            throw new RuntimeException("Un utilisateur avec ce login existe déjà");
        } else if (dao.ajouter(utilisateur)) {
            return utilisateur;
        } else {
            throw new RuntimeException("Une erreur inattendue s'est produite lors de l'ajout");
        }
    }

    public Utilisateur getUser(int id) {
        Utilisateur user = dao.getUser(id);
        if (user == null) {
            throw new RuntimeException("Utilisateur introuvable");
        }
        return user;
    }

    public ArrayList<Utilisateur> lister() {
        return dao.lister();
    }

    public Utilisateur modifier(Utilisateur utilisateur) {
        // Optionnel : vérifier si un autre utilisateur a déjà ce login
        Utilisateur user = dao.getByLogin(utilisateur.getLogin());
        if (user != null && user.getId() != utilisateur.getId()) {
            throw new RuntimeException("Un autre utilisateur utilise déjà ce login");
        }
        
        if (dao.modifier(utilisateur)) {
            return utilisateur;
        } else {
            throw new RuntimeException("Erreur lors de la modification de l'utilisateur");
        }
    }

    public boolean supprimer(int id) {
        if (dao.supprimer(id)) {
            return true;
        } else {
            throw new RuntimeException("Erreur lors de la suppression de l'utilisateur");
        }
    }

    public Utilisateur authentifier(String login, String password) {
        Utilisateur user = dao.authentifier(login, password);
        if (user == null) {
            throw new RuntimeException("Login ou mot de passe incorrect");
        }
        return user;
    }
}
