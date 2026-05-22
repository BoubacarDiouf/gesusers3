package mapper;

import beans.Utilisateur;
import web.form.AddUserForm;
import web.form.UpdateUserForm;

public class UserMapper {

    public static Utilisateur toUser(AddUserForm form) {
        Utilisateur u = new Utilisateur();
        u.setNom(form.getNom());
        u.setPrenom(form.getPrenom());
        u.setLogin(form.getLogin());
        u.setPassword(form.getPassword());
        return u;
    }
    
    public static Utilisateur toUser(UpdateUserForm form) {
        Utilisateur u = new Utilisateur();
        u.setId(form.getId());
        u.setNom(form.getNom());
        u.setPrenom(form.getPrenom());
        u.setLogin(form.getLogin());
        u.setPassword(form.getPassword());
        return u;
    }
}
