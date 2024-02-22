package dao;

import java.util.ArrayList;
import java.util.List;

import annotations.TableName;
import dto.IngredientDTO;
import service.DS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
@TableName("ingredients")
public class IngredientDAODatabase extends GenericDAO<IngredientDTO> implements IGenericDAO<IngredientDTO> {

    @Override
    public List<IngredientDTO> findAll() {
        List<IngredientDTO> list = new ArrayList<IngredientDTO>();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM " + super.getTableName());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_name"), rs.getDouble("ing_price")));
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
            PreparedStatement ps = con.prepareStatement("SELECT * FROM " + super.getTableName() + " WHERE ing_id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_name"), rs.getDouble("ing_price"));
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
                    .prepareStatement("INSERT INTO " + super.getTableName() +" (ing_name, ing_price) VALUES (?, ?)");
            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrix());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean delete(IngredientDTO item) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("DELETE FROM ingredients WHERE ing_id = ?");
            ps.setInt(1, item.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean update(IngredientDTO item) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("UPDATE ingredients SET ing_name = ? ,ing_price = ? WHERE ing_id = ?");
            ps.setString(1, item.getName());
            ps.setInt(2, item.getId());
            ps.setInt(3, item.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}
