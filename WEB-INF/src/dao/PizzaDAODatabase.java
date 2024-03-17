package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.IngredientDTO;
import dto.PizzaDTO;
import exceptions.DuplicateValueException;
import service.DS;
public class PizzaDAODatabase implements IGenericDAO<PizzaDTO>{

    /**
     * Permet de recuperer une pizza grâce à son identifiant
     * @param id l'identifiant de la pizza
     * @return La pizza recherché, ou null si la pizza est introuvable ou inexistant
     */
    @Override
    public PizzaDTO findByID(Integer id) {
        IGenericDAO<IngredientDTO> db = new IngredientDAODatabase();
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM pizza WHERE piz_id = ?");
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

    /**
     * Donne la liste de tous les objets contenu dans la table pizza
     * @return List<PizzaDTO> Liste des objets pizzas
     */
    public List<PizzaDTO> findAll(){
        try (Connection con = DS.getConnection()) {

            IGenericDAO<IngredientDTO> db = new IngredientDAODatabase();

            List<PizzaDTO> list = new ArrayList<PizzaDTO>();
            List<IngredientDTO> listIngredient;
            
            PreparedStatement ps = con.prepareStatement("SELECT * from pizza");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {

                listIngredient = new ArrayList<IngredientDTO>();

                PreparedStatement ps2 = con.prepareStatement("SELECT * FROM utilise WHERE piz_id = ?");
                ps2.setInt(1, rs.getInt("piz_id"));
                ResultSet rs2 = ps2.executeQuery();
                while(rs2.next()){
                    listIngredient.add(db.findByID(rs2.getInt("ing_id")));
                }

                list.add(new PizzaDTO(rs.getInt("piz_id"), rs.getString("piz_name"), rs.getString("piz_crust"), rs.getInt("piz_price"), listIngredient));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Permet d'ajouter une pizza à la base de donnée
     * @param item la pizza à ajouter
     * @return un boolean indiquant la réussite de l'opération
     * @throws DuplicateValueException 
     */
    @Override
    public PizzaDTO save(PizzaDTO item) throws DuplicateValueException {
        try (Connection con = DS.getConnection()) {

            con.setAutoCommit(false);
            PreparedStatement ps = con.prepareStatement("INSERT INTO pizza (piz_name, piz_crust, piz_price) VALUES (?, ?, ?)",  Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, item.getNom());
            ps.setString(2, item.getPates());
            if(item.getPrix() > 0) ps.setInt(3, item.getPrix());
            else ps.setInt(3, calculerPrixPizza(item.getIngredients()));

            if (ps.executeUpdate() != 1) 
                return null;
            
            ResultSet generatedKeys = ps.getGeneratedKeys();
            if (generatedKeys.next()) {
                item.setId(generatedKeys.getInt(1));
                PreparedStatement ps2 = con.prepareStatement("INSERT INTO utilise VALUES (?, ?)");
                for (IngredientDTO ingredientDTO : item.getIngredients()) {
                        ps2.setInt(1, ingredientDTO.getId());
                        ps2.setInt(2, item.getId());
                        ps2.addBatch();
                }
                for (Integer reussite : ps.executeBatch()) {
                    if(reussite != 1) {
                        con.rollback();
                        return null;
                    }
                }
                con.commit();
                return item;
            }
            return null;
        } catch (SQLException e) {
            if (e.getMessage().contains("duplicate key value violates unique constraint \"pizza_piz_name_key\"")) {
                throw new DuplicateValueException("Duplicate entry for pizza name");
            } else {
                e.printStackTrace();
            }
            return null;
        }
    }

    /**
     * Supprime de la base de donné l'objet pizza en paramétre
     * @param id l'identifiant de la pizza
     * @return un boolean indiquant la réussite de l'opération
     */
    @Override
    public Boolean delete(Integer id) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM pizza WHERE piz_id = ?");
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Permet de modifié une pizza de la base de donné
     * @param item la pizza modifié
     * @param id l'identifiant de la pizza à modifié
     * @return un boolean indiquant la réussite de l'opération
     */
    @Override
    public Boolean update(PizzaDTO item, Integer id) {
        try (Connection con = DS.getConnection()) {

            // donner l'id de la pizza a la pizza modifié, qui est actuellement null
            item.setId(id);
            // recuperer l'ancienne pizza a modifié
            PizzaDTO oldItem = findByID(item.getId());

            System.out.println("ITEM GET NOM : " + item.getNom());
            System.out.println("DONC : " + item.getNom() == null);
            System.out.println("FIN FIN FIN");

            // verifier si des champs sont nuls (dans le cas d'un PATCH par ex) et remplacer par ancienne info
            if(item.getNom().equals(null)) item.setNom(oldItem.getNom());
            if(item.getPates().equals(null)) item.setPates(oldItem.getPates());
            if(item.getIngredients().equals(null)) item.setIngredients(oldItem.getIngredients());
            
            // changer la pizza
            PreparedStatement ps = con
                    .prepareStatement("UPDATEpizza SET piz_name = ? , piz_crust = ? ,piz_price = ? WHERE piz_id = ?");
            ps.setString(1, item.getNom());
            ps.setString(2, item.getPates());
            ps.setDouble(3, calculerPrixPizza(item.getIngredients()));
            ps.setInt(4, item.getId());

            // supprimer tous les ingredients de la pizza
            deleteIngredients(item.getIngredients(), id);

            // remplacer tous les ingredient de la pizza
            PreparedStatement ps2 = con.prepareStatement("INSERT INTO utilise VALUES (?, ?)");
            for (IngredientDTO ingredientDTO : item.getIngredients()) {
                    ps2.setInt(1, ingredientDTO.getId());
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
     * Permet de calculer le prix d'une pizza par rapport au prix des ingredients qui la composent
     * @param listIngredient la liste d'ingredient de la pizza
     * @return Le prix total de la pizza
     */
    private int calculerPrixPizza(List<IngredientDTO> listIngredient){
        int price = 0;
        for (IngredientDTO ingredientDTO : listIngredient) {
            price += ingredientDTO.getPrix();
        }
        return price + 2;
    }

    public boolean deleteIngredient(Integer pizzaID, Integer ingredientID){
        System.out.println("DELETE INGREDIENT : " + ingredientID + " " + pizzaID);
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM utilise WHERE ing_id = ? AND piz_id = ?");
            ps.setInt(1, ingredientID);
            ps.setInt(2, pizzaID);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Permet de supprimmer tous les ingredients d'une pizza
     * @param listIngredient la liste d'ingredient de la pizza
     * @param pizzaId l'identifiant de la pizza
     * @return un boolean indiquant la réussite de l'opération
     */
    private boolean deleteIngredients(List<IngredientDTO> listIngredient, Integer pizzaId){
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con
                    .prepareStatement("DELETE FROM utilise WHERE ing_id = ? AND piz_id = ?");

            for (IngredientDTO ingredientDTO : listIngredient) {
                ps.setInt(1, ingredientDTO.getId());
                ps.setInt(2, pizzaId);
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

    public boolean addIngredient(Integer idIng, Integer idPiz) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO utilise VALUES (?, ?)");
            ps.setInt(1, idIng);
            ps.setInt(2, idPiz);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}