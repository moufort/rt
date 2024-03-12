package controllers;

import dao.CommandeDAODatabase;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import service.DS;
import dto.CommandeDTO;

@WebServlet("/commandes/*")
public class CommandesRestAPI extends GenericRestAPI<CommandeDTO> {

    @Override
    public void init() throws ServletException {
        super.db = new CommandeDAODatabase();
        DS.attachContext(this.getServletContext());
        super.type = CommandeDTO.class;
        super.init();
    }   
}
