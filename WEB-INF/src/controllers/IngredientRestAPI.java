package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.DS;
import dao.GenericDAO;
import dao.IngredientDAODatabase;
import dto.IngredientDTO;

@WebServlet("/ingredients/*")
public class IngredientRestAPI extends HttpServlet {

    private GenericDAO<IngredientDTO> db = new IngredientDAODatabase();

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

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        ObjectMapper mapper = new ObjectMapper();
        String data;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()))) {
            data = reader.readLine();
        }
        System.out.println(data);
        IngredientDTO obj = mapper.readValue(data, IngredientDTO.class);
        publish(resp, obj);
    }

    private void sendAsJson(HttpServletResponse resp, Object obj) throws IOException {
        if (obj == null)
            resp.sendError(404);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(resp.getOutputStream(), obj);
    }

    private void publish(HttpServletResponse resp, IngredientDTO obj) throws IOException {
        if (db.findByID(obj.getId()) != null)
            resp.sendError(409);
        db.save(obj);
        sendAsJson(resp, db.findByID(obj.getId()));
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
