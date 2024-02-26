package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import annotations.TableName;
import dto.CommandeDTO;
import dto.IngredientDTO;
import dto.PizzaDTO;
import service.DS;

@TableName("commande")
public class CommandeDAODatabase extends GenericDAO<CommandeDTO>{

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
            
            while(rs2.next()) listPizza.add(db.findByID(rs2.getInt("piz_id")));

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
            con.setAutoCommit(false);

            PreparedStatement ps2 = con.prepareStatement("INSERT INTO commande (com_user, com_date, com_price) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            ps2.setString(1, item.getUserNom());
            ps2.setDate(2, new java.sql.Date(item.getDate().getTime()));
            ps2.setDouble(3, item.getFinalPrix());
            
            int affectedRows = ps2.executeUpdate();
            if (affectedRows == 0) {
                con.rollback();
                return false;
            }

            try (ResultSet generatedKeys = ps2.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int comId = generatedKeys.getInt(1); 
                    List<PizzaDTO> listIngredient = item.getCommandePizza();
                    PreparedStatement ps = con.prepareStatement("INSERT INTO contient VALUES (?, ?)");
                    for (PizzaDTO pizzaDTO : listIngredient) {
                        ps.setInt(1, comId); 
                        ps.setInt(2, pizzaDTO.getId());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                    con.commit();
                    return true;
                } else {
                    con.rollback();
                    return false;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public Boolean update(CommandeDTO item, Integer id) {
        try (Connection con = DS.getConnection()) {

            item.setId(id);
            CommandeDTO oldItem = findByID(item.getId());

            // if(item.getName().equals(null)) item.setName(oldItem.getName());
            // if(item.getPrix() == null) item.setPrix(oldItem.getPrix());

            PreparedStatement ps = con.prepareStatement("UPDATE commande SET com_name = ? , com_date = ? ,com_price = ? WHERE com_id = ?");
            ps.setString(1, item.getUserNom());
            ps.setDate(2, new java.sql.Date(item.getDate().getTime()));
            ps.setDouble(3, item.getFinalPrix());
            ps.setInt(4, item.getId());

            // TODO:  PAS FINI MANQUE MODIFICATION DE LISTE DES PIZZAS
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private double calculerPrixCommande(List<PizzaDTO> listPizza){
        double price = 0;
        for (PizzaDTO pizzaDTO : listPizza) {
            price += pizzaDTO.getPrix();
        }
        return price;
    }

    private boolean deletePizza(List<PizzaDTO> listPizza, Integer commandeId){
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("DELETE FROM contient WHERE piz_id = ? AND com_id = ?");

            for (PizzaDTO pizzaDTO : listPizza) {
                ps.setInt(1, pizzaDTO.getId());
                ps.setInt(2, commandeId);
                ps.addBatch();
            }

            boolean isGood = true;
            for (Integer reussite : ps.executeBatch();) {
                if(reussite != 1) isGood = false;
            }
            con.commit();
            if(!isGood) con.rollback();
            return isGood;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
