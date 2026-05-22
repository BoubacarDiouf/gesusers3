package web.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import service.UserService;

@WebServlet("/delete")
public class DeleteUserServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private UserService service = new UserService();
    private static final String LIST_USERS_REDIRECT = "list";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                service.supprimer(id);
            } catch (Exception e) {
                // Gérer l'erreur (ex: id invalide)
            }
        }
        response.sendRedirect(LIST_USERS_REDIRECT);
    }
}
