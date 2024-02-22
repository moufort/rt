// package controllers;

// import java.io.IOException;
// import java.io.PrintWriter;

// import jakarta.servlet.ServletException;
// import jakarta.servlet.ServletRequest;
// import jakarta.servlet.ServletResponse;
// import jakarta.servlet.annotation.WebServlet;
// import jakarta.servlet.http.Cookie;
// import jakarta.servlet.http.HttpServlet;


// @WebServlet("/authentification")

// public class Authentification extends HttpServlet {

//     @Override
//     public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        

//         // Verifier si posséde un cookie avec authentification (APIToken)

//         //Sinonn Verifier si il y a des paramétres pour s'authentifier puis mettre cookie

//         //Sinon Afficher un formulaire html avec login + mdp qui appele cette servlet


//         Cookie monCookie
//         res.setContentType("text/html;charset=UTF-8");
//         PrintWriter out = res.getWriter();
//         out.println( "<head><title>servlet JoueursChoisies</title>" );
//         out.println( "<META content=\"charset=UTF-8\"></head><body><center>" );

//         out.println("<h1> CEST MOI HAHAHAHA </h1>");
//     }
    
// }
