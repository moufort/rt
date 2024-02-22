package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dto.CommandeDTO;
import dto.IngredientDTO;
import dto.PizzaDTO;
import service.DS;

public class CommandeDAODatabase implements IGenericDAO<CommandeDTO>{

    @Override
    public List<CommandeDTO> findAll() {
        List<CommandeDTO> list = new ArrayList<CommandeDTO>();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT com_id FROM commande");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(findByID(rs.getInt("com_id")));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public CommandeDTO findByID(Integer id) {
        IGenericDAO<PizzaDTO> db = new PizzaDAODatabase();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM commande WHERE com_id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            // Crée une liste avec tous les ingredients de la pizza
            List<PizzaDTO> listPizza = new ArrayList<PizzaDTO>();

            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM contient WHERE com_id = ?");
            ps2.setInt(1, id);
            ResultSet rs2 = ps2.executeQuery();
            while(rs2.next()){
                listPizza.add(db.findByID(rs2.getInt("piz_id")));
            }

            if (rs.next()) {
                return new CommandeDTO(rs.getInt("com_id"), rs.getString("com_user"), rs.getDate("com_date"), rs.getDouble("com_price"), listPizza);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Boolean save(CommandeDTO item) {
        try (Connection con = DS.getConnection()) {

            // Ajouter une liste avec tous les ingredients de la pizza
            List<PizzaDTO> listIngredient = item.getCommandePizza();
            PreparedStatement ps = con
                    .prepareStatement("INSERT INTO contient VALUES (?, ?)");
            for (PizzaDTO pizzaDTO : listIngredient) {
                    ps.setInt(1, item.getId());
                    ps.setInt(2, pizzaDTO.getId());
            }

            PreparedStatement ps2 = con
                    .prepareStatement("INSERT INTO commande (com_user, com_date, com_price) VALUES (?, ?, ?)");
            ps2.setString(1, item.getUserNom());
            ps2.setDate(2, (java.sql.Date) item.getDate());
            ps2.setDouble(3, item.getFinalPrix());
            return ps.executeUpdate() == 1 && ps2.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean delete(CommandeDTO item) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("DELETE FROM commande WHERE com_id = ?");
            ps.setInt(1, item.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean update(CommandeDTO item) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("UPDATE commande SET com_name = ? , com_date = ? ,com_price = ? WHERE com_id = ?");
            ps.setString(1, item.getUserNom());
            ps.setDate(2, (java.sql.Date) item.getDate());
            ps.setDouble(3, item.getFinalPrix());
            ps.setInt(4, item.getId());

            // PAS FINI MANQUE MODIFICATION DE LISTE DES PIZZAS
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
