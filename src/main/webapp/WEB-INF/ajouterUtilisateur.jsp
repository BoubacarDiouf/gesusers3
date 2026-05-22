<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <% request.setAttribute("pageTitle", "Ajout d'un utilisateur" ); %>
        <%@include file="inc/header.jsp" %>
            <section>
                <h1 id="titre-principal">Ajout d'un utilisateur</h1>
                <% if (request.getAttribute("erreur") != null) { %>
                    <p style="color:red; text-align:center;"><%= request.getAttribute("erreur") %></p>
                <% } %>
                <form class="main" method="post" action="add">
                    <div class="formItem">
                        <label>Prénom</label>
                        <input type="text" name="prenom">
                    </div>
                    <div class="formItem">
                        <label>Nom</label>
                        <input type="text" name="nom">
                    </div>
                    <div class="formItem">
                        <label>Login</label>
                        <input type="text" name="login">
                    </div>
                    <div class="formItem">
                        <label>Password</label>
                        <input type="password" name="password">
                    </div>
                    <div class="formItem">
                        <input type="submit" value="Ajouter">
                    </div>
                </form>
            </section>
            <%@include file="inc/footer.jsp" %>