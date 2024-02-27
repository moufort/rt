package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import annotations.TableName;
import service.DS;
public abstract class GenericDAO<T> implements IGenericDAO<T> {
    private String tableName;


    /**
     * Constructeur de GenericDAO, crée une annotation TableName
     */
    public GenericDAO() {
        TableName tableNameAnnotation = this.getClass().getAnnotation(TableName.class);
        if (tableNameAnnotation != null) {
            this.tableName = tableNameAnnotation.value();
        } else {
            throw new IllegalArgumentException("No @TableName annotation found on class " + this.getClass().getName());
        }
    }

    /**
     * Donne le nom de la table
     * @return String le nom de la table
     */
    public String getTableName() {
        return tableName;
    }

    /**
     * Donne la liste de tous les objets contenu dans la table T
     * @return List<T> Liste des objets T
     */
    public List<T> findAll(){
        try (Connection con = DS.getConnection()) {
            List<T> list = new ArrayList<T>();
            
            PreparedStatement ps = con.prepareStatement("SELECT " + getTableName().substring(0, 3) + "_id FROM " + getTableName());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(findByID(rs.getInt(getTableName().substring(0, 3)+ "_id")));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Donne l'objet de la table T ayant pour identifiant le paramétre id
     * @param id l'identifiant de l'objet
     * @return T l'objet
     */
    public abstract T findByID(Integer id);

    /**
     * Sauvegarde dans la base de donné l'objet T
     * @param obj L'objet T
     * @return un boolean indiquant la réussite de l'opération
     */
    public abstract Boolean save(T obj);

    /**
     * Supprime de la base de donné l'objet T en paramétre
     * @param id l'identifiant de l'objet
     * @return un boolean indiquant la réussite de l'opération
     */
    @Override
    public Boolean delete(Integer id) {
        try (Connection con = DS.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM " + getTableName() +" WHERE " + getTableName().substring(0, 3) + "_id = ?");
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Modifie un objet T dans la base de donnée
     * @param obj L'objet T
     * @return un boolean indiquant la réussite de l'opération
     */
    public abstract Boolean update(T obj, Integer id);
}
