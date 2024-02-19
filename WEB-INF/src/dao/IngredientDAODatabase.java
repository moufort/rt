package src.dao;

import java.util.ArrayList;
import java.util.List;

import src.dto.IngredientDTO;
import src.service.DS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class IngredientDAODatabase implements DAOIngredient {

    private Connection service = DS.getConnection();

    @Override
    public List<IngredientDTO> findAll() {
        List<IngredientDTO> list = new ArrayList<IngredientDTO>();
        try {
            PreparedStatement ps = service.prepareStatement("SELECT * FROM ingredients");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new IngredientDTO(rs.getInt("id"), rs.getString("name")));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public IngredientDTO findById(Integer id) {
        try {
            PreparedStatement ps = service.prepareStatement("SELECT * FROM ingredients WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new IngredientDTO(rs.getInt("id"), rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Boolean save(IngredientDTO item) {
        try {
            PreparedStatement ps = service
                    .prepareStatement("INSERT INTO ingredients (id, name) VALUES (?, ?)");
            ps.setInt(1, item.getId());
            ps.setString(2, item.getName());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}
