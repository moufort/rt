package dao;

import java.util.ArrayList;
import java.util.List;

import dto.IngredientDTO;
import service.DS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class IngredientDAODatabase implements GenericDAO<IngredientDTO> {


    @Override
    public List<IngredientDTO> findAll() {
        List<IngredientDTO> list = new ArrayList<IngredientDTO>();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM ingredients");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_nom")));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public IngredientDTO findByID(Integer id) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM ingredients WHERE ing_id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_nom"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Boolean save(IngredientDTO item) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("INSERT INTO ingredients (ing_id, ing_nom) VALUES (?, ?)");
            ps.setInt(1, item.getId());
            ps.setString(2, item.getName());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}
