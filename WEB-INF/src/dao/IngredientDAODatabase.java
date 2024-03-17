package dao;

import dto.IngredientDTO;
import exceptions.DuplicateValueException;
import service.DS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
public class IngredientDAODatabase implements IGenericDAO<IngredientDTO>{

    /**
     * Permet de retrouver un ingredient de la base de donnée grâce à son identifiant
     * @param id l'identifiant de l'ingredient recherché
     * @return L'ingredient recherché, ou null si l'ingredient est introuvable ou inexistant
     */
    @Override
    public IngredientDTO findByID(Integer id) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM ingredients WHERE ing_id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println(new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_name"), rs.getDouble("ing_price")).toString());
                return new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_name"), rs.getDouble("ing_price"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Donne la liste de tous les objets contenu dans la table ingredient
     * @return List<IngredientDTO> Liste des objets ingredients
     */
    public List<IngredientDTO> findAll(){
        try (Connection con = DS.getConnection()) {
            List<IngredientDTO> list = new ArrayList<IngredientDTO>();
            
            PreparedStatement ps = con.prepareStatement("SELECT * from ingredients");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_name"), rs.getDouble("ing_price")));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Permet d'ajouter un ingredient à la base de donné
     * @param item l'ingredient à ajouter
     * @return un boolean indiquant la réussite de l'opération
     * @throws DuplicateValueException 
     */
    @Override
    public IngredientDTO save(IngredientDTO item) throws DuplicateValueException {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO ingredients (ing_name, ing_price) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrix());
            if (ps.executeUpdate() == 1) {
                ResultSet generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int generatedId = generatedKeys.getInt(1);
                    item.setId(generatedId);
                }
                return item;
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("duplicate key value violates unique constraint \"ingredients_ing_name_key\"")) {
                throw new DuplicateValueException("Duplicate entry for ingredient name");
            } else {
                e.printStackTrace();
            }
        }
        return null;
    }
    
    /**
     * Supprime de la base de donné l'objet ingredient en paramétre
     * @param id l'identifiant de l'ingredient
     * @return un boolean indiquant la réussite de l'opération
     */
    @Override
    public Boolean delete(Integer id) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM ingredients WHERE ing_id = ?");
            ps.setInt(1, id);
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

            PreparedStatement ps = con.prepareStatement("UPDATE ingredients SET ing_name = ? ,ing_price = ? WHERE ing_id = ?");
            ps.setString(1, item.getName());
            ps.setDouble(2, item.getPrix());
            ps.setInt(3, item.getId());
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public IngredientDTO findByName(String name) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM ingredients WHERE ing_name = ?");
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new IngredientDTO(rs.getInt("ing_id"), rs.getString("ing_name"), rs.getDouble("ing_price"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
