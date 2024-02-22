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
                // list.add(new PizzaDTO(rs.getString("pizza_name"), rs.getString("piz_crust"), rs.getInt("piz_price"), null));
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
        System.out.println("entry pizza");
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
                PreparedStatement ps3 = con.prepareStatement("SELECT * FROM ingredients WHERE ing_id = ?");
                ps3.setInt(1, rs2.getInt("ing_id"));
                ResultSet rs3 = ps3.executeQuery();
                if (rs3.next()) {
                    listIngredient.add(new IngredientDTO(rs3.getInt("ing_id"), rs3.getString("ing_name"), rs3.getDouble("ing_price")));
                }
            }

            if (rs.next()) {
                System.out.println(rs.getString("piz_name"));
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

            // Ajouter une liste avec tous les ingredients de la pizza
            List<IngredientDTO> listIngredient = item.getIngredients();
            PreparedStatement ps = con
                    .prepareStatement("INSERT INTO utilise VALUES (?, ?)");
            for (IngredientDTO ingredientDTO : listIngredient) {
                    ps.setInt(1, ingredientDTO.getId());
                    ps.setInt(2, item.getId());
            }

            PreparedStatement ps2 = con
                    .prepareStatement("INSERT INTO " + super.getTableName() +"(name, pates, prix) VALUES (?, ?, ?)");
            ps2.setString(1, item.getNom());
            ps2.setString(2, item.getPates());
            ps2.setInt(3, item.getPrix());
            return ps.executeUpdate() == 1 && ps2.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean delete(PizzaDTO item) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("DELETE FROM pizza WHERE piz_id = ?");
            ps.setInt(1, item.getId());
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
            ps.setString(1, item.getUserNom());
            ps.setString(2, (java.sql.Date) item.getDate());
            ps.setDouble(3, item.getFinalPrix());
            ps.setInt(4, item.getId());

            // PAS FINI MANQUE MODIFICATION DE LISTE DES INGREDIENTS
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }   
}