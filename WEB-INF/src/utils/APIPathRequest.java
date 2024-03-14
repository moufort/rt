package utils;

public class APIPathRequest {
    private String path;
    private String[] pathArray;

    private String entity = null;
    private Integer id = null;
    private String columnInfo = null;

    public APIPathRequest(String entity, String path) {
        this.entity = entity;
        this.path = path;
        if (path != null)
            this.pathArray = path.split("/");
    }

    public Boolean parse() {
        if (pathArray == null) 
            return true;
        if (pathArray.length > 3) 
            return false;
        if (pathArray.length > 1) {
            try {
                this.id = Integer.parseInt(pathArray[1]);
            } catch (NumberFormatException e) {
                return false;
            }
        }
        if (pathArray.length > 2) {
            System.out.println(pathArray[2]);
            this.columnInfo = pathArray[2];
        }
        return true;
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
        System.out.println(this.entity + " " + this.id + " " + this.columnInfo);
        return this.entity != null && this.id != null && this.columnInfo == null;
    }

    public String getColumnInfo() {
        return this.columnInfo;
    }

    public Boolean haveAllParams() {
        return this.entity != null && this.id != null && this.columnInfo != null;
    }

    public Boolean columnInfoIsInteger() {
        try {
            System.out.println(this.columnInfo + "columnInfoIsInteger");
            Integer.parseInt(this.columnInfo);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
