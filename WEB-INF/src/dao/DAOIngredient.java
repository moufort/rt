package dao;

import java.util.List;

import dto.IngredientDTO;

public interface DAOIngredient {
    public List<IngredientDTO> findAll();

    public IngredientDTO findById(Integer id);

    public Boolean save(IngredientDTO item);
}
