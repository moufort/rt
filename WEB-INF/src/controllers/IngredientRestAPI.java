package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import com.fasterxml.jackson.databind.JsonNode;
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
import exceptions.APITPathResquestParseException;

@WebServlet("/ingredients/*")
public class IngredientRestAPI extends HttpServlet {

    private GenericDAO<IngredientDTO> db = new IngredientDAODatabase();
    private APIPathRequest apiPathRequest;

    @Override
    public void init() throws ServletException {
        DS.attachContext(this.getServletContext());
        super.init();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
                System.out.println("path : " + req.getPathInfo());
        this.apiPathRequest = new APIPathRequest("ingredients" ,req.getPathInfo());
        
        try {
            this.apiPathRequest.parse();
            if (this.apiPathRequest.haveAllParams()) 
                sendAsJsonWithKey(resp, db.findByID(this.apiPathRequest.getID()), this.apiPathRequest.getColumnInfo());
            if (this.apiPathRequest.haveOnlyIDAndEntity()) 
                sendAsJson(resp, db.findByID(this.apiPathRequest.getID()));
            if (this.apiPathRequest.haveOnlyEntity()) 
                sendAsJson(resp, db.findAll());

        } catch (APITPathResquestParseException e) {
            resp.sendError(400);
            return;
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

    private void sendAsJsonWithKey(HttpServletResponse resp, Object obj, String key) throws IOException {
        if (obj == null)
            resp.sendError(404);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        ObjectMapper mapper = new ObjectMapper();

        String jsonString = mapper.writeValueAsString(obj);
        JsonNode rootNode = mapper.readTree(jsonString);
        mapper.writeValue(resp.getOutputStream(), rootNode.get(key));
    }

    private void publish(HttpServletResponse resp, IngredientDTO obj) throws IOException {
        if (db.findByID(obj.getId()) != null)
            resp.sendError(409);
        db.save(obj);
        sendAsJson(resp, db.findByID(obj.getId()));
    }

    // private String[] verifyParams(String path) {
    //     if (path == null) 
    //         path = "/";
    //     String[] parts = path.split("/");
    //     for (String e : parts) {
    //         System.out.print("path : " + e);
    //         System.out.println();
    //     }
    //     System.out.println(" " + parts.length);
    //     if (parts.length > 3) 
    //         return null;
    //     if (parts.length > 1) {
    //         try {
    //             Integer.parseInt(parts[1]);
    //         } catch (NumberFormatException e) {
    //             return null;
    //         }
    //     }
    //     if (parts.length > 2) if (!(parts[2] + "").equals("name")) return null;
    //     return parts; 
    // }

}
