package controllers;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import dao.IngredientDAODatabase;
import dto.IngredientDTO;

@WebServlet("/ingredients/*")
public class IngredientRestAPI extends GenericRestAPI<IngredientDTO> {

    @Override
    public void init() throws ServletException {
        super.db = new IngredientDAODatabase();
        super.init();
    }

    @Override
    protected IngredientDTO parseData(String data) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(data, IngredientDTO.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
