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
import web.form.UpdateUserForm;

@WebServlet("/update")
public class UpdateUserServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private UserService service = new UserService();
    private static final String UPDATE_USER_FORM = "/WEB-INF/modifierUtilisateur.jsp";
    private static final String LIST_USERS_REDIRECT = "list";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                Utilisateur utilisateur = service.getUser(id);
                request.setAttribute("utilisateur", utilisateur);
                getServletContext().getRequestDispatcher(UPDATE_USER_FORM).forward(request, response);
                return;
            } catch (Exception e) {
                // Erreur de parsing ou utilisateur non trouvé
            }
        }
        response.sendRedirect(LIST_USERS_REDIRECT);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        UpdateUserForm form = UpdateUserForm.fromMap(request.getParameterMap());
        
        if (form.isValid()) {
            Utilisateur utilisateur = UserMapper.toUser(form);
            try {
                service.modifier(utilisateur);
                response.sendRedirect(LIST_USERS_REDIRECT);
                return;
            } catch (RuntimeException e) {
                request.setAttribute("erreur", e.getMessage());
            }
        } else {
            request.setAttribute("erreurs", form.getErrors());
        }
        
        request.setAttribute("utilisateur", UserMapper.toUser(form));
        getServletContext().getRequestDispatcher(UPDATE_USER_FORM).forward(request, response);
    }
}
