package src.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import src.dto.IngredientDTO;
import src.dto.PizzaDTO;
import src.service.DS;

public class PizzaDAODatabase implements DAOPizza{

    @Override
    public List<PizzaDTO> findAll() {
        List<PizzaDTO> list = new ArrayList<PizzaDTO>();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM pizza");
            ResultSet rs = ps.executeQuery();

            // Crée une liste avec tous les ingredients de la pizza

            while (rs.next()) {
                list.add(new PizzaDTO(rs.getString("pizza_name"), rs.getString("pizza-pates"), rs.getInt("pizza_prix"), null));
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
            PreparedStatement ps = con.prepareStatement("SELECT * FROM ingredients WHERE pizza_name = '?'");
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            // Crée une liste avec tous les ingredients de la pizza

            if (rs.next()) {
                return new PizzaDTO(rs.getString("pizza_name"), rs.getString("pizza-pates"), rs.getInt("pizza_prix"), null);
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

            PreparedStatement ps = con
                    .prepareStatement("INSERT INTO pizza (name, pates, prix) VALUES (?, ?, ?)");
            ps.setString(1, item.getNom());
            ps.setString(2, item.getPates());
            ps.setInt(3, item.getPrix());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    
}
