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
            PreparedStatement ps = con.prepareStatement("SELECT pizza_id FROM pizza");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                // list.add(new PizzaDTO(rs.getString("pizza_name"), rs.getString("pizza-pates"), rs.getInt("pizza_prix"), null));
                list.add(findByID(rs.getInt("pizza_id")));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public PizzaDTO findByID(Integer id) {
        System.out.println("entry pizzza");
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM pizza WHERE pizza_id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            // Crée une liste avec tous les ingredients de la pizza
            List<IngredientDTO> listIngredient = new ArrayList<IngredientDTO>();

            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM utilise WHERE pizza_id = ?");
            ps2.setInt(1, id);
            ResultSet rs2 = ps2.executeQuery();
            while(rs2.next()){
                PreparedStatement ps3 = con.prepareStatement("SELECT * FROM ingredients WHERE ing_id = ?");
                ps3.setInt(1, rs2.getInt("ing_id"));
                ResultSet rs3 = ps3.executeQuery();
                if (rs3.next()) {
                    listIngredient.add(new IngredientDTO(rs3.getInt("ing_id"), rs3.getString("ing_nom"), rs3.getInt("ing_prix")));
                }
            }

            if (rs.next()) {
                System.out.println(rs.getString("pizza_nom"));
                return new PizzaDTO(rs.getInt("pizza_id"), rs.getString("pizza_nom"), rs.getString("pizza_pates"), rs.getInt("pizza_prix"), listIngredient);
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