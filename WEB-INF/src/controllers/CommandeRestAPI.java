package controllers;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.CommandeDAODatabase;
import dao.DAOPizza;
import dao.PizzaDAODatabase;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.DS;
import dao.GenericDAO;
import dto.CommandeDTO;
import dto.IngredientDTO;

@WebServlet("/commandes/*")
public class CommandeRestAPI extends HttpServlet {

    private GenericDAO<CommandeDTO>  db = new CommandeDAODatabase();

    @Override
    public void init() throws ServletException {
        DS.attachContext(this.getServletContext());
        super.init();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String[] info = verifyParams(req.getPathInfo());
        if (info == null) {
            resp.sendError(400);
            return;
        }

        if (info != null) {
            if (info.length > 1) {
                Integer id = Integer.parseInt(info[1]);
                sendAsJson(resp, db.findByID(id));
            }
        }
        sendAsJson(resp, db.findAll());
    }

    private void sendAsJson(HttpServletResponse resp, Object obj) throws IOException {
        if (obj == null)
            resp.sendError(404);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(resp.getOutputStream(), obj);
        return;
    }

    private String[] verifyParams(String path) {
        if (path == null)
            path = "/";
        String[] parts = path.split("/");
        if (parts.length >= 3)
            return null;
        if (parts.length > 1) {
            try {
                Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                return null;
            }
            if (parts.length > 2) {
                String ig = parts[0];
                for (int idx = 0; idx < ig.length(); idx++) {
                    if ((ig.charAt(idx) >= 'z' && ig.charAt(idx) <= 'a')
                            || (ig.charAt(idx) >= 'Z' && ig.charAt(idx) <= 'A') || ig.charAt(idx) != ' ')
                        return null;
                }
            }
        }
        return parts;
    }
    
}
