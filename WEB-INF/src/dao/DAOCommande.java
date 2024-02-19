package src.dao;

import java.util.List;

import src.dto.CommandeDTO;
import src.dto.CommandeDTO;

public interface DAOCommande {

    public List<CommandeDTO> findAll();

    public CommandeDTO findById(Integer id);

    public Boolean save(CommandeDTO item);
    
}
