package dao;

import annotations.TableName;
import dto.IngredientDTO;
import service.DS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
@TableName("ingredients")
public class IngredientDAODatabase extends GenericDAO<IngredientDTO>{

    /**
     * Permet de retrouver un ingredient de la base de donnée grâce à son identifiant
     * @param id l'identifiant de l'ingredient recherché
     * @return L'ingredient recherché, ou null si l'ingredient est introuvable ou inexistant
     */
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

    /**
     * Permet d'ajouter un ingredient à la base de donné
     * @param item l'ingredient à ajouter
     * @return un boolean indiquant la réussite de l'opération
     */
    @Override
    public Boolean save(IngredientDTO item) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO " + super.getTableName() +" (ing_name, ing_price) VALUES (?, ?)");
            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrix());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Permet de modifieé un ingredient de la base de donné grâce a son id
     * @param item l'ingredient modifié
     * @param id l'identifiant de l'ingredient à modifié
     * @return un boolean indiquant la réussite de l'opération
     */
    @Override
    public Boolean update(IngredientDTO item, Integer id) {
        try (Connection con = DS.getConnection()) {
            item.setId(id);
            IngredientDTO oldItem = findByID(item.getId());

            if(item.getName().equals(null)) item.setName(oldItem.getName());
            if(item.getPrix() == null) item.setPrix(oldItem.getPrix());

            PreparedStatement ps = con.prepareStatement("UPDATE " + super.getTableName() +" SET ing_name = ? ,ing_price = ? WHERE ing_id = ?");
            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrix());
            ps.setInt(3, item.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
