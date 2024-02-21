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

    private static final String databaseName = "ingredients";

    @Override
    public List<IngredientDTO> findAll() {
        List<IngredientDTO> list = new ArrayList<IngredientDTO>();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM " + databaseName);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_nom"), rs.getInt("ing_prix")));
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
            PreparedStatement ps = con.prepareStatement("SELECT * FROM " + databaseName + " WHERE ing_id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_nom"), rs.getInt("ing_prix"));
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
<<<<<<< HEAD
                    .prepareStatement("INSERT INTO ingredients (ing_nom, ing_prix) VALUES (?, ?)");
            ps.setString(1, item.getName());
            ps.setInt(2, item.getPrix());
=======
                    .prepareStatement("INSERT INTO " + databaseName + " (ing_id, ing_nom) VALUES (?, ?)");
            ps.setInt(1, item.getId());
            ps.setString(2, item.getName());
>>>>>>> de6ed16 (IMPL : name and selectorColumn)
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static String getDatabaseName() {
        return databaseName;
    }

}
