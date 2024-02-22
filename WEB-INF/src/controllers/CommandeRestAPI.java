package controllers;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.CommandeDAODatabase;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import service.DS;
import dto.CommandeDTO;

@WebServlet("/commandes/*")
public class CommandeRestAPI extends GenericRestAPI<CommandeDTO> {

    @Override
    public void init() throws ServletException {
        super.db = new CommandeDAODatabase();
        DS.attachContext(this.getServletContext());
        super.init();
    }

    @Override
    protected CommandeDTO parseData(String data) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(data, CommandeDTO.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
        
}
