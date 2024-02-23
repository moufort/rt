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

    public GenericDAO() {
        TableName tableNameAnnotation = this.getClass().getAnnotation(TableName.class);
        if (tableNameAnnotation != null) {
            this.tableName = tableNameAnnotation.value();
        } else {
            throw new IllegalArgumentException("No @TableName annotation found on class " + this.getClass().getName());
        }
    }

    public String getTableName() {
        return tableName;
    }

    public List<T> findAll(){
        List<T> list = new ArrayList<T>();
        try (Connection con = DS.getConnection()) {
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

    public abstract T findByID(Integer id);

    public abstract Boolean save(T obj);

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

    public abstract Boolean update(T obj);
}
