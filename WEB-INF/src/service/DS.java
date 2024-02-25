package service;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

import controllers.GenericRestAPI;
import controllers.IngredientRestAPI;
import jakarta.servlet.ServletContext;

import java.io.IOException;

public class DS {

    private String url;
    private String nom;
    private String mdp;

    private static DS instance;
    private static ServletContext context;
    
    private static final String PSQL_PROPERTIES = "psql.properties";

    private DS() {
        try {
            Class.forName("org.postgresql.Driver");
            loadProperties();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void loadProperties() {
        Properties p = new Properties();
        try (InputStream inputStream = DS.context.getResourceAsStream("WEB-INF/res/" + PSQL_PROPERTIES);) {
            if (inputStream != null) {
                p.load(inputStream);
                this.url = p.getProperty("url");
                this.nom = p.getProperty("user");
                this.mdp = p.getProperty("pass");
            } else {
                System.err.println("Le fichier psql.properties n'a pas été trouvé.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Connection connexion() {
        try {
            return DriverManager.getConnection(this.url, this.nom, this.mdp);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private static DS getInstance() {
        if (DS.instance == null)
            DS.instance = new DS();
        return DS.instance;
    }

    public static Connection getConnection() {
        return getInstance().connexion();
    }

    public static void attachContext(ServletContext context) {
        DS.context = context;
    }

    public static void main(String[] args) {
        // DS.getInstance().getConnection();
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        String url = "jdbc:postgresql://localhost:5432/but2";
        String nom = "postgres";
        String mdp = "Quentinm2004*2112";
        Connection con = null;
        try {
            con =DriverManager.getConnection(url, nom, mdp);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM ingredients");
            ResultSet rs = ps.executeQuery();

            System.out.println(rs.next()); 
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        try {
            con.close();
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}