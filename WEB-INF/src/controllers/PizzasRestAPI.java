package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import dao.PizzaDAODatabase;
import dto.IngredientDTO;
import dto.PizzaDTO;
import exceptions.APITPathResquestParseException;
import exceptions.APITPathResquestParseStringThreePositionDetectedException;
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
            if (((PizzaDAODatabase) super.db).deleteIngredient( this.apiPathRequest.getID(), Integer.parseInt(this.apiPathRequest.getColumnInfo()))) {
                resp.setStatus(200);
            } else {
                resp.sendError(405);
                return;
            }
        } else {
            super.doDelete(req, resp);
        }
        PizzaDTO obj = db.findByID(this.apiPathRequest.getID());

        
        new JsonServletAnalyser(obj, resp).send();
        resp.setStatus(200);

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
            System.out.println(obj.toString());
            if (((PizzaDAODatabase) super.db).addIngredient( this.apiPathRequest.getID(), obj.getId())) {
                resp.setStatus(200);
            } else {
                resp.sendError(405);
                return;
            }
        } else {
            super.doPost(req, resp);
        }
        PizzaDTO obj = db.findByID(this.apiPathRequest.getID());

        
        new JsonServletAnalyser(obj, resp).send();
        resp.setStatus(200);
    }
}
