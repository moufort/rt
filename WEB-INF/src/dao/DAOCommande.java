package dao;

import java.util.List;

import dto.CommandeDTO;

public interface DAOCommande {

    public List<CommandeDTO> findAll();

    public CommandeDTO findById(Integer id);

    public Boolean save(CommandeDTO item);
    
}
