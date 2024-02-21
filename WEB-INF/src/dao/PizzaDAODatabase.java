package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.IngredientDTO;
import dto.PizzaDTO;
import service.DS;

public class PizzaDAODatabase implements DAOPizza {

    @Override
    public List<PizzaDTO> findAll() {
        List<PizzaDTO> list = new ArrayList<PizzaDTO>();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT pizza_name FROM pizza");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                // list.add(new PizzaDTO(rs.getString("pizza_name"), rs.getString("pizza-pates"), rs.getInt("pizza_prix"), null));
                list.add(findByName(rs.getString("pizza_name")));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public PizzaDTO findByName(String name) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM pizza WHERE pizza_name = '?'");
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            // Crée une liste avec tous les ingredients de la pizza
            List<IngredientDTO> listIngredient = new ArrayList<IngredientDTO>();
            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM utilise WHERE pizza_name = '?'");
            ps.setString(1, name);
            ResultSet rs2 = ps2.executeQuery();
            while(rs2.next()){
                listIngredient.add(new IngredientDTO(rs2.getInt("ing_id"), rs2.getString("ing_nom"), rs2.getInt("ing_prix")));
            }

            if (rs.next()) {
                return new PizzaDTO(rs.getString("pizza_name"), rs.getString("pizza-pates"), rs.getInt("pizza_prix"), listIngredient);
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
                    .prepareStatement("INSERT INTO ingredients (ing_nom, ing_prix) VALUES (?, ?)");
            for (IngredientDTO ingredientDTO : listIngredient) {
                    ps.setString(1, ingredientDTO.getName());
                    ps.setInt(2, ingredientDTO.getPrix());
            }

            PreparedStatement ps2 = con
                    .prepareStatement("INSERT INTO pizza (name, pates, prix) VALUES (?, ?, ?)");
            ps2.setString(1, item.getNom());
            ps2.setString(2, item.getPates());
            ps2.setInt(3, item.getPrix());
            return ps.executeUpdate() == 1 && ps2.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    
}
