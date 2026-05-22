package web.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import beans.Utilisateur;
import mapper.UserMapper;
import service.UserService;
import web.form.AddUserForm;

@WebServlet("/add")
public class AddUserServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private UserService service = new UserService();
    private static final String ADD_USER_FORM = "/WEB-INF/ajouterUtilisateur.jsp";
    private static final String LIST_USERS_REDIRECT = "list";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        getServletContext().getRequestDispatcher(ADD_USER_FORM).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        AddUserForm form = AddUserForm.fromMap(request.getParameterMap());
        
        if (form.isValid()) {
            Utilisateur utilisateur = UserMapper.toUser(form);
            try {
                service.ajouter(utilisateur);
                response.sendRedirect(LIST_USERS_REDIRECT);
                return;
            } catch (RuntimeException e) {
                request.setAttribute("erreur", e.getMessage());
            }
        } else {
            request.setAttribute("erreurs", form.getErrors());
        }
        
        // Si erreur, on renvoie vers le formulaire
        request.setAttribute("utilisateur", form); // Pour pré-remplir les champs valides si nécessaire (dépend de comment le JSP est fait)
        getServletContext().getRequestDispatcher(ADD_USER_FORM).forward(request, response);
    }
}
