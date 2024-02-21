package dao;

import java.util.List;

import dto.PizzaDTO;

public interface DAOPizza {

    public List<PizzaDTO> findAll();

    public PizzaDTO findByID(Integer id);

    public Boolean save(PizzaDTO item);
    
}
