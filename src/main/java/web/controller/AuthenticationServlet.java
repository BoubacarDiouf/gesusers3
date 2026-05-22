package web.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import beans.Utilisateur;
import service.UserService;

@WebServlet("/login")
public class AuthenticationServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private UserService service = new UserService();
    private static final String LOGIN_VIEW = "/WEB-INF/login.jsp";
    private static final String LIST_USERS_REDIRECT = "list";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("logout".equals(action)) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            response.sendRedirect("login");
        } else {
            getServletContext().getRequestDispatcher(LOGIN_VIEW).forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String login = request.getParameter("login");
        String pass = request.getParameter("password");
        
        try {
            Utilisateur utilisateur = service.authentifier(login, pass);
            HttpSession session = request.getSession();
            session.setAttribute("userSession", utilisateur);
            response.sendRedirect(LIST_USERS_REDIRECT);
        } catch (RuntimeException e) {
            request.setAttribute("erreur", e.getMessage());
            getServletContext().getRequestDispatcher(LOGIN_VIEW).forward(request, response);
        }
    }
}
