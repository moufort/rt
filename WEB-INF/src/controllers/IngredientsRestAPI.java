package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import dao.IngredientDAODatabase;
import dto.IngredientDTO;

@WebServlet("/ingredients/*")
public class IngredientsRestAPI extends GenericRestAPI<IngredientDTO> {

    @Override
    public void init() throws ServletException {
        super.db = new IngredientDAODatabase();
        super.type = IngredientDTO.class;
        super.init();
    }
}
