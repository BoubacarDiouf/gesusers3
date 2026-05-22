package web.form;

import java.util.Map;

public class AddUserForm extends AbstractUserForm {

    private String nom;
    private String prenom;
    private String login;
    private String password;

    public static AddUserForm fromMap(Map<String, String[]> parameters) {
        AddUserForm form = new AddUserForm();
        if (parameters.containsKey("nom")) form.setNom(parameters.get("nom")[0]);
        if (parameters.containsKey("prenom")) form.setPrenom(parameters.get("prenom")[0]);
        if (parameters.containsKey("login")) form.setLogin(parameters.get("login")[0]);
        if (parameters.containsKey("password")) form.setPassword(parameters.get("password")[0]);
        return form;
    }

    @Override
    protected void validate() {
        if (nom == null || nom.trim().isEmpty()) {
            errors.put("nom", "Le nom est obligatoire");
        }
        if (prenom == null || prenom.trim().isEmpty()) {
            errors.put("prenom", "Le prénom est obligatoire");
        }
        if (login == null || login.trim().isEmpty()) {
            errors.put("login", "Le login est obligatoire");
        }
        if (password == null || password.trim().isEmpty()) {
            errors.put("password", "Le mot de passe est obligatoire");
        }
    }

    // Getters and Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
