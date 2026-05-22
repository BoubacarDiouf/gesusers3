package web.controller;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import beans.Utilisateur;
import service.UserService;

@WebServlet("/list")
public class ListUserServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private UserService service = new UserService();
    private static final String LIST_USER_VIEW = "/WEB-INF/listerUtilisateurs.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ArrayList<Utilisateur> utilisateurs = service.lister();
        request.setAttribute("utilisateurs", utilisateurs);
        getServletContext().getRequestDispatcher(LIST_USER_VIEW).forward(request, response);
    }
}
