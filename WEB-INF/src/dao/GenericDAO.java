package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import annotations.TableName;
import dto.IngredientDTO;
import service.DS;
public abstract class GenericDAO<T> {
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
}
