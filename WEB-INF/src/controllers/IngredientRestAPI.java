package src.controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import src.dao.DAOIngredient;
import src.dao.IngredientDAODatabase;
import src.dto.IngredientDTO;

@WebServlet("/ingredients/*")
public class IngredientRestAPI extends HttpServlet {
    private DAOIngredient db = new IngredientDAODatabase();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String info = req.getPathInfo();
        if (info != null) {
            String[] parts = info.split("/");
            if (parts.length > 1) {
                Integer id = Integer.parseInt(parts[1]);
                sendAsJson(resp, db.findById(id));
            } else
                sendAsJson(resp, db.findAll());
        }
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
        if (db.findById(obj.getId()) != null)
            resp.sendError(409);
        db.save(obj);
        sendAsJson(resp, db.findById(obj.getId()));
    }
}
