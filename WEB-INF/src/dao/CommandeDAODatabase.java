package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

import dto.CommandeDTO;
import dto.PizzaDTO;
import service.DS;

public class CommandeDAODatabase implements IGenericDAO<CommandeDTO>{

    /**
     * Permet de recuperer une commande grâce à son identifiant
     * @param id l'identifiant de la commande
     * @return La commande recherché, ou null si la commande est introuvable ou inexistant
     */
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

    /**
     * Donne la liste de tous les objets contenu dans la table pizza
     * @return List<PizzaDTO> Liste des objets pizzas
     */
    public List<CommandeDTO> findAll(){
        try (Connection con = DS.getConnection()) {

            IGenericDAO<PizzaDTO> db = new PizzaDAODatabase();

            List<CommandeDTO> list = new ArrayList<CommandeDTO>();
            List<PizzaDTO> listPizza;
            
            PreparedStatement ps = con.prepareStatement("SELECT * from commande");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {

                listPizza = new ArrayList<PizzaDTO>();

                PreparedStatement ps2 = con.prepareStatement("SELECT * FROM contient WHERE com_id = ?");
                ps2.setInt(1, rs.getInt("com_id"));
                ResultSet rs2 = ps2.executeQuery();
                while(rs2.next()) listPizza.add(db.findByID(rs2.getInt("piz_id")));

                list.add(new CommandeDTO(rs.getInt("com_id"), rs.getString("com_user"), rs.getDate("com_date"), rs.getDouble("com_price"), listPizza));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Permet d'ajouter une commande à la base de donnée
     * @param item la commande à ajouter
     * @return un boolean indiquant la réussite de l'opération
     */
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

    /**
     * Supprime de la base de donné l'objet commande en paramétre
     * @param id l'identifiant de la commande
     * @return un boolean indiquant la réussite de l'opération
     */
    @Override
    public Boolean delete(Integer id) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM commande WHERE com_id = ?");
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Permet de modifié une commande de la base de donné
     * @param item la commande modifié
     * @param id l'identifiant de la commande à modifié
     * @return un boolean indiquant la réussite de l'opération
     */
    @Override
    public Boolean update(CommandeDTO item, Integer id) {
        try (Connection con = DS.getConnection()) {

            // donner l'id de la commande a la commande modifié, qui est actuellement null
            item.setId(id);
            // recuperer l'ancienne commande a modifié
            CommandeDTO oldItem = findByID(item.getId());

            // verifier si des champs sont nuls (dans le cas d'un PATCH par ex) et remplacer par ancienne infos
            if(item.getUserNom().equals(null)) item.setUserNom(oldItem.getUserNom());
            if(item.getFinalPrix() == null) item.setFinalPrix(oldItem.getFinalPrix());
            if(item.getDate() == null) item.setDate(oldItem.getDate());
            if(item.getCommandePizza().equals(null)) item.setCommandePizza(oldItem.getCommandePizza());

            // changer la commande
            PreparedStatement ps = con.prepareStatement("UPDATE commande SET com_name = ? , com_date = ? ,com_price = ? WHERE com_id = ?");
            ps.setString(1, item.getUserNom());
            ps.setDate(2, new java.sql.Date(item.getDate().getTime()));
            ps.setDouble(3, calculerPrixCommande(item.getCommandePizza()));
            ps.setInt(4, item.getId());

            // supprimer toutes les pizzas de la commande
            deletePizza(item.getCommandePizza(), id);

            // remplacer toutes les pizzas de la commande
            PreparedStatement ps2 = con.prepareStatement("INSERT INTO contient VALUES (?, ?)");
            for (PizzaDTO pizzaDTO : item.getCommandePizza()) {
                    ps2.setInt(1, pizzaDTO.getId());
                    ps2.setInt(2, item.getId());
                    ps2.addBatch();
            }
            ps2.executeBatch();


            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Permet de calculer le prix d'une commande par rapport au prix des pizzas qui la composent
     * @param listPizza la liste de pizza de la commande
     * @return Le prix total de la commande
     */
    private double calculerPrixCommande(List<PizzaDTO> listPizza){
        double price = 0;
        for (PizzaDTO pizzaDTO : listPizza) {
            price += pizzaDTO.getPrix();
        }
        return price;
    }

    public boolean deletePizza(Integer pizzaID){
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM contient WHERE piz_id = ?");
            ps.setInt(1, pizzaID);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Permet de supprimmer toutes les pizzas d'une commande
     * @param listPizza la liste de pizza de la commande
     * @param commandeId l'identifiant de la commande
     * @return un boolean indiquant la réussite de l'opération
     */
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
            for (Integer reussite : ps.executeBatch()) {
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
