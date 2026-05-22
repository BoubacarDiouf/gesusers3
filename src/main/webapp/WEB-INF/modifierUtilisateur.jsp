<%@ page import="beans.Utilisateur" %>
    <%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
        <% request.setAttribute("pageTitle", "Modifier un utilisateur" ); %>
            <%@include file="inc/header.jsp" %>
                <section>
                    <h1 id="titre-principal">Modifier un utilisateur</h1>
                    <% if (request.getAttribute("erreur") != null) { %>
                        <p style="color:red; text-align:center;"><%= request.getAttribute("erreur") %></p>
                    <% } %>
                    <% Utilisateur utilisateur=(Utilisateur) request.getAttribute("utilisateur"); %>
                        <form class="main" method="post" action="update">
                            <input type="hidden" name="id" value="<%= utilisateur.getId() %>">
                            <div class="formItem">
                                <label>Prénom</label>
                                <input type="text" name="prenom" value="<%= utilisateur.getPrenom() %>">
                            </div>
                            <div class="formItem">
                                <label>Nom</label>
                                <input type="text" name="nom" value="<%= utilisateur.getNom() %>">
                            </div>
                            <div class="formItem">
                                <label>Login</label>
                                <input type="text" name="login" value="<%= utilisateur.getLogin() %>">
                            </div>
                            <div class="formItem">
                                <label>Password</label>
                                <input type="password" name="password" value="<%= utilisateur.getPassword() %>">
                            </div>
                            <div class="formItem">
                                <input type="submit" value="Modifier">
                            </div>
                        </form>
                </section>
                <%@include file="inc/footer.jsp" %>