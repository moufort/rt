package controllers;

import java.io.IOException;

import dao.PizzaDAODatabase;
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

        if (!this.apiPathRequest.parse())
            resp.sendError(400);

        PizzaDTO obj = db.findByID(this.apiPathRequest.getID());
        if (db.delete(this.apiPathRequest.getID())) {
            resp.setStatus(200);
        } else {
            resp.sendError(405);
            return;
        }
        new JsonServletAnalyser(obj, resp).send();
        resp.setStatus(200);
        
        if (this.apiPathRequest.haveAllParams()) {
            if (((PizzaDAODatabase) super.db).deleteIngredient(this.apiPathRequest.getIdColumnInfo())) {
                resp.setStatus(200);
            } else {
                resp.sendError(405);
                return;
            }
        }
    }
}
