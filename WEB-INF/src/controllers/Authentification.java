package controllers;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import utils.JwtManager;


@WebServlet("/users/token")

public class Authentification extends HttpServlet {

    private String lienOrigine;

    @Override
    public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        if(req.getParameter("login") != null && req.getParameter("mdp") != null){

            String cle = JwtManager.createJWT(req.getParameter("login"), req.getParameter("mdp"));

            resp.setHeader("Authorization", cle);

        }else{

            resp.setContentType("text/html;charset=UTF-8");
            PrintWriter out = resp.getWriter();
            out.println( "<head><title>Authentification</title>" );
            out.println( "<META content=\"charset=UTF-8\"></head><body><center>" );
            out.println("<p>mon formulaire</p>\n" + //
                                "    <form action=\"/users/token\" method=\"GET\">\n" + //
                                "        <label>Login</label>\n" + //
                                "        <input name=\"Login\" type=\"text\">\n" + //
                                "        <label>Password</label>\n" + //
                                "        <input name=\"Password\" type=\"text\">\n" + //
                                "        <input type=\"submit\">\n" + //
                                "    </form>");
            out.println( "</center> </body>" );

        }
    }


    
}
