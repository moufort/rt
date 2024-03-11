package utils;

import exceptions.APITPathResquestParseException;
import exceptions.APITPathResquestParseStringThreePositionDetectedException;

public class APIPathRequest {
    private String path;
    private String[] pathArray;

    private String entity;
    private Integer id;
    private String columnInfo;

    private Integer idColumnInfo;

    public APIPathRequest(String entity, String path) {
        this.entity = entity;
        this.path = path;
        if (path != null)
            this.pathArray = path.split("/");
    }

    public Boolean parse() throws APITPathResquestParseException, APITPathResquestParseStringThreePositionDetectedException {
        Boolean result = true;
        if (pathArray == null) 
            return true;
        if (pathArray.length > 3) 
            result=false;
        if (pathArray.length > 1) {
            try {
                this.entity = pathArray[0];
                this.id = Integer.parseInt(pathArray[1]);
            } catch (NumberFormatException e) {
                result=false;
            }
        }
        
        if (pathArray.length > 2) {
            this.columnInfo = pathArray[2];
        }
        try {
            if (columnInfo != null) {
                this.idColumnInfo = Integer.parseInt(columnInfo);
                throw new APITPathResquestParseStringThreePositionDetectedException("Detected: " + path);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        
        if (result == false) {
            throw new APITPathResquestParseException("Invalid path: " + path);
        }
        return result;
    }

    public String getPath() {
        return path;
    }

    public String[] getPathArray() {
        return pathArray;
    }

    public String getEntity() {
        return this.entity;
    }

    public Boolean haveOnlyEntity() {
        return this.entity != null && this.id == null && this.columnInfo == null;
    }

    public Integer getID() {
        return this.id;
    }

    public Boolean haveOnlyIDAndEntity() {
        return this.entity != null && this.id != null && this.columnInfo == null;
    }

    public String getColumnInfo() {
        return this.columnInfo;
    }

    public Boolean haveAllParams() {
        return this.entity != null && this.id != null && this.columnInfo != null;
    }

    public Integer getIdColumnInfo() {
        return this.idColumnInfo;
    }
}
