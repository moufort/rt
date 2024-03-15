package controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import io.jsonwebtoken.Claims;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.DS;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import utils.JwtManager;


@WebServlet("/users/token")

public class Authentification extends HttpServlet {

    @Override
    public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println( "<head><title>Authentification</title>" );
        out.println( "<META content=\"charset=UTF-8\"></head><body><center>" );
        out.println();


        //verifier si login et mdp
        if(req.getParameter("login") != null && req.getParameter("mdp") != null){

            DS.attachContext(this.getServletContext());

            out.println("Entrer");

            try (Connection con = DS.getConnection()) {
                //Verifier si login et mdp son dans base de donnée
                PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE users_login = ? AND users_pwd = ?");
                ps.setString(1, req.getParameter("login"));
                ps.setString(2, req.getParameter("mdp"));
                ResultSet rs = ps.executeQuery();

                // Si base de donnée connu, alors crée clé
                if (rs.next()) {
                    String cle = JwtManager.createJWT(req.getParameter("login"), req.getParameter("mdp"));
                    out.println("<h1>Vous avez été reconnu ! Voici votre clé</h1>");
                    out.println("<p>" + cle + "</p>");
                    resp.setHeader("Authorization", "Bearer " + cle);
                }else{
                    out.println("<h1>Vous n'avez pas été reconnu ! </h1>");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }else{
            out.println("<META HTTP-EQUIV=\"Refresh\" CONTENT=\"0; URL='../'\">");
        }
    }
}
