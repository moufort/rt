package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import annotations.TableName;
import dto.IngredientDTO;
import dto.PizzaDTO;
import service.DS;
@TableName("pizza")
public class PizzaDAODatabase extends GenericDAO<PizzaDTO> implements IGenericDAO<PizzaDTO> {

    @Override
    public List<PizzaDTO> findAll() {
        List<PizzaDTO> list = new ArrayList<PizzaDTO>();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT piz_id FROM " + super.getTableName());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(findByID(rs.getInt("piz_id")));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public PizzaDTO findByID(Integer id) {
        IGenericDAO<IngredientDTO> db = new IngredientDAODatabase();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM " + super.getTableName() + " WHERE piz_id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            // Crée une liste avec tous les ingredients de la pizza
            List<IngredientDTO> listIngredient = new ArrayList<IngredientDTO>();
            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM utilise WHERE piz_id = ?");
            ps2.setInt(1, id);
            ResultSet rs2 = ps2.executeQuery();
            while(rs2.next()){
                listIngredient.add(db.findByID(rs2.getInt("ing_id")));
            }

            if (rs.next()) {
                return new PizzaDTO(rs.getInt("piz_id"), rs.getString("piz_name"), rs.getString("piz_crust"), rs.getInt("piz_price"), listIngredient);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    @Override
    public Boolean save(PizzaDTO item) {
        try (Connection con = DS.getConnection()) {

            PreparedStatement ps2 = con
                    .prepareStatement("INSERT INTO " + super.getTableName() +"(piz_name, piz_crust, piz_price) VALUES (?, ?, ?)");
            ps2.setString(1, item.getNom());
            ps2.setString(2, item.getPates());
            ps2.setInt(3, item.getPrix());

            if(ps2.executeUpdate() != 1) return false;

            PizzaDTO newItem = findByName(item.getNom());

            // Ajouter une liste avec tous les ingredients de la pizza
            List<IngredientDTO> listIngredient = item.getIngredients();
            PreparedStatement ps = con
                    .prepareStatement("INSERT INTO utilise VALUES (?, ?)");
            for (IngredientDTO ingredientDTO : listIngredient) {
                    ps.setInt(1, ingredientDTO.getId());
                    ps.setInt(2, newItem.getId());
            }

            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean delete(Integer id) {
        try (Connection con = DS.getConnection()) {

            PreparedStatement ps = con
                    .prepareStatement("DELETE FROM pizza WHERE piz_id = ?");
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean update(PizzaDTO item) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("UPDATE pizza SET piz_name = ? , piz_crust = ? ,piz_price = ? WHERE piz_id = ?");
            ps.setString(1, item.getNom());
            ps.setString(2, item.getPates());
            ps.setDouble(3, item.getPrix());
            ps.setInt(4, item.getId());

            // PAS FINI MANQUE MODIFICATION DE LISTE DES INGREDIENTS

            
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private PizzaDTO findByName(String name) {
        IGenericDAO<IngredientDTO> db = new IngredientDAODatabase();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM " + super.getTableName() + " WHERE piz_name = ?");
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return findByID(rs.getInt("piz_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}