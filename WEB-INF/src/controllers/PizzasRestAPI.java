package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import dao.IngredientDAODatabase;
import dao.PizzaDAODatabase;
import dto.IngredientDTO;
import dto.PizzaDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.APIPathRequest;
import utils.JsonServletAnalyser;

@WebServlet("/pizzas/*")
public class PizzasRestAPI extends GenericRestAPI<PizzaDTO> {

    @Override
    public void init() throws ServletException {
        super.db = new PizzaDAODatabase();
        super.type = PizzaDTO.class;
        super.init();
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        this.apiPathRequest = new APIPathRequest(super.getEntity() ,req.getPathInfo());
        if (!this.apiPathRequest.parse()) {
            resp.sendError(400);
            return;
        }
        if (this.apiPathRequest.columnInfoIsInteger()) {
            if (!((PizzaDAODatabase) super.db).deleteIngredient( this.apiPathRequest.getID(), Integer.parseInt(this.apiPathRequest.getColumnInfo()))) {
                resp.sendError(405);
                return;
            }
            new JsonServletAnalyser(db.findByID(this.apiPathRequest.getID()), resp).send();
            resp.setStatus(200);
        } else {
            super.doDelete(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.apiPathRequest = new APIPathRequest(super.getEntity() ,req.getPathInfo());
        if (!this.apiPathRequest.parse()) {
            resp.sendError(400);
            return;
        }
        
        if (this.apiPathRequest.haveOnlyIDAndEntity()) {
            BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()));
            String data = reader.readLine();
            IngredientDTO obj = (IngredientDTO) GenericRestAPI.parseData(data, IngredientDTO.class);
            if (obj.getId() == 0) {
                obj = ((IngredientDAODatabase) new IngredientDAODatabase()).findByName(obj.getName());
                if (obj == null) {
                    resp.sendError(404, "ingredient not found");
                    return;
                }
            }
            if (!((PizzaDAODatabase) super.db).addIngredient(obj.getId(), this.apiPathRequest.getID())) {
                resp.sendError(405, "this ingredient already exist in pizza");
                return;
            }
            new JsonServletAnalyser(db.findByID(this.apiPathRequest.getID()), resp).send();
            resp.setStatus(200);
        } else {
            super.doPost(req, resp);
        }

    }
}
