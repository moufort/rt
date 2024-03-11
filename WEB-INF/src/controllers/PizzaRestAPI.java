package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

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
public class PizzaRestAPI extends GenericRestAPI<PizzaDTO> {

    @Override
    public void init() throws ServletException {
        super.db = new PizzaDAODatabase();
        super.init();
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        this.apiPathRequest = new APIPathRequest(super.getEntity() ,req.getPathInfo());

        try {
            this.apiPathRequest.parse();
            PizzaDTO obj = db.findByID(this.apiPathRequest.getID());
            if (db.delete(this.apiPathRequest.getID())) {
                resp.setStatus(200);
            } else {
                resp.sendError(405);
                return;
            }
            new JsonServletAnalyser(obj, resp).send();
        } catch (APITPathResquestParseException e) {
            resp.sendError(400);
            return;
        } catch (APITPathResquestParseStringThreePositionDetectedException e) {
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
}
