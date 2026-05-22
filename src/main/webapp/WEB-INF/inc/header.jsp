<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="utf-8">
        <title>${pageTitle}</title>
        <link rel="stylesheet" type="text/css"
            href="<%= request.getContextPath() %>/css/design.css?v=<%= System.currentTimeMillis() %>">
        <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@300;400;500;700&display=swap" rel="stylesheet">
    </head>

    <body>
        <header>
            <div class="header-content">
                Gestion des utilisateurs
            </div>
        </header>
        <nav>
            <ul>
                <% if (session.getAttribute("userSession") != null) { 
                    beans.Utilisateur u = (beans.Utilisateur) session.getAttribute("userSession");
                %>
                    <li><a href="add">Ajouter</a></li>
                    <li><a href="list">Lister</a></li>
                    <li><a href="login?action=logout" style="color:#ff6b6b;">Déconnexion (<%= u.getLogin() %>)</a></li>
                <% } else { %>
                    <li><a href="login">Se connecter</a></li>
                <% } %>
            </ul>
        </nav>