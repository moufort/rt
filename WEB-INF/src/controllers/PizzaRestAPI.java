package controllers;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.PizzaDAODatabase;
import dto.PizzaDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/pizzas/*")
public class PizzaRestAPI extends GenericRestAPI<PizzaDTO> {

    @Override
    public void init() throws ServletException {
        super.db = new PizzaDAODatabase();
        super.init();
    }

    @Override
    protected void doPost(jakarta.servlet.http.HttpServletRequest req, jakarta.servlet.http.HttpServletResponse resp)
            throws ServletException, IOException {
                
        super.doPost(req, resp);

    }
}
