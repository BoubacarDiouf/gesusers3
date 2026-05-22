<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setAttribute("pageTitle", "Connexion - Gestion des Utilisateurs"); %>
<jsp:include page="inc/header.jsp" />

<main>
    <h2>Connexion</h2>
    
    <% if (request.getAttribute("erreur") != null) { %>
        <p style="color:red;"><%= request.getAttribute("erreur") %></p>
    <% } %>

    <form action="login" method="post" class="form-container">
        <div class="form-group">
            <label for="login">Login :</label>
            <input type="text" id="login" name="login" required>
        </div>
        
        <div class="form-group">
            <label for="password">Mot de passe :</label>
            <input type="password" id="password" name="password" required>
        </div>
        
        <button type="submit" class="btn-submit">Se connecter</button>
    </form>
</main>

<jsp:include page="inc/footer.jsp" />
