package src.dao;

import java.util.List;

import src.dto.PizzaDTO;

public interface DAOPizza {

    public List<PizzaDTO> findAll();

    public PizzaDTO findByName(String name);

    public Boolean save(PizzaDTO item);
    
}
