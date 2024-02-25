package utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import service.DS;


@WebServlet("/test")

public class testConnection extends HttpServlet {

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        out.println( "<head><title>servlet JoueursChoisies</title>" );
        out.println( "<META content=\"charset=UTF-8\"></head><body><center>" );

        out.println( "<h1>Commencé</h1>" );
        // out.println(DS.getConnection());
        

        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM ingredients");
            ResultSet rs = ps.executeQuery();

            out.println(ps.executeQuery().getString(0));
        } catch (SQLException e) {
            e.printStackTrace();
            out.println("erreur SQL");
        }
        
        out.println( "<h1>Terminé</h1>" );
    }
    
}
