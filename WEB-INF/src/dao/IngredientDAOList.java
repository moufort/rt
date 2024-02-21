package dao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import dto.IngredientDTO;

public class IngredientDAOList implements GenericDAO<IngredientDTO> {
    private List<IngredientDTO> data;

    public IngredientDAOList() {
        this.data = Arrays.asList(new IngredientDTO(01, "poivrons", 2), new IngredientDTO(02, "chorizo", 4),
                new IngredientDTO(03, "lardons", 3));
    }

    @Override
    public List<IngredientDTO> findAll() {
        return this.data;
    }

    @Override
    public IngredientDTO findByID(Integer id) {
        for (IngredientDTO obj : this.data)
            if (obj.getId() == id)
                return obj;
        return null;
    }

    @Override
    public Boolean save(IngredientDTO item) {
        ArrayList<IngredientDTO> list = new ArrayList<>(this.data);
        Boolean result = list.add(item);
        this.data = list;
        return result;
    }
}
