package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.IGenericDAO;
import dto.GenericDTO;
import io.jsonwebtoken.Claims;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.DS;
import utils.APIPathRequest;
import utils.JsonServletAnalyser;
import utils.JwtManager;

public abstract class GenericRestAPI<T extends GenericDTO> extends HttpServlet {
    protected IGenericDAO<T> db;
    protected APIPathRequest apiPathRequest;
    protected Class<T> type;
    private String entity;

    public GenericRestAPI() {
    }

    @Override
    public void init() throws ServletException {
        DS.attachContext(this.getServletContext());
        this.entity = this.getClass().getSimpleName().replace("RestAPI", "").toLowerCase();
        System.out.println("Entity : " + this.entity);
        super.init();
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String method = req.getMethod();
       
        if (method.equals("GET")) {
            doGet(req, resp);
        } else {
            
            if(!verifyToken(req)) resp.sendError(401);
            else if (method.equals("POST")) {
                doPost(req, resp);
            } else if (method.equals("DELETE")) {
                doDelete(req, resp);
            } else if (method.equals("PATCH")) {
                doPut(req, resp);
            } else if (method.equals("PUT")) {
                doPut(req, resp);
            } else {
                resp.sendError(405);
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
                // System.out.println("path : " + req.getPathInfo());
        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());
        
        if (!this.apiPathRequest.parse())
            resp.sendError(400);
        Object obj = null;
        String filter = null;
        if (this.apiPathRequest.haveAllParams()) {
            obj = db.findByID(this.apiPathRequest.getID());
            filter = this.apiPathRequest.getColumnInfo();      
        }
        if (this.apiPathRequest.haveOnlyIDAndEntity()) {
            System.out.println("ID : " + this.apiPathRequest.getID());
            obj = db.findByID(this.apiPathRequest.getID());
        }
        if (this.apiPathRequest.haveOnlyEntity()) 
            obj = db.findAll();
        
        if (obj == null){
            resp.sendError(404);
            return;
        }

        if (filter != null) 
            new JsonServletAnalyser(obj, resp).filter(filter).send();
        else 
            new JsonServletAnalyser(obj, resp).send();
        resp.setStatus(200);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());

        BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()));
            if (!this.apiPathRequest.parse())
                resp.sendError(400);
            String data = reader.readLine();
            T obj = parseData(data);
            
            if (db.save(obj)) {
                obj = db.findByID(obj.getId());
                resp.setStatus(201);
            } else {
                resp.sendError(400);
                return;
            }
            new JsonServletAnalyser(obj, resp).send();
            resp.setStatus(200);

    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        System.out.println(req.getPathInfo());
                // System.out.println(req.getPathInfo());
        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());

        if (!this.apiPathRequest.parse())
            resp.sendError(400);
            T obj = db.findByID(this.apiPathRequest.getID());
            if (db.delete(this.apiPathRequest.getID())) {
                resp.setStatus(200);
            } else {
                resp.sendError(405);
                return;
            }
            new JsonServletAnalyser(obj, resp).send();
            resp.setStatus(200);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());

        if (!this.apiPathRequest.parse())
            resp.sendError(400);
            String data;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()))) {
                data = reader.readLine();
            }
            T obj = parseData(data);
            if (db.update(obj, this.apiPathRequest.getID())) {
                resp.setStatus(200);
            } else {
                resp.sendError(400);
            }
            new JsonServletAnalyser(db.findByID(this.apiPathRequest.getID()), resp).send();
            resp.setStatus(200);
    }

    protected void doPatch(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        System.out.println(req.getPathInfo());
            //  throws ServletException, IOException {
                 // System.out.println(req.getPathInfo());
        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());

        if (!this.apiPathRequest.parse())
            resp.sendError(400);
            String data;
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()))) {
                data = reader.readLine();
            }
            T obj = parseData(data);
            if (db.update(obj, this.apiPathRequest.getID())) {
                resp.setStatus(200);
            } else {
                resp.sendError(400);
            }
            new JsonServletAnalyser(db.findByID(this.apiPathRequest.getID()), resp).send();
            resp.setStatus(200);
    }

    public String getEntity() {
        return this.entity;
    }

    public T parseData(String data) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(data, type);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Object parseData(String data, Class<? extends GenericDTO> type) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(data, type);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    private boolean verifyToken(HttpServletRequest req){
        String token = req.getHeader("Authorization");
        if( token != null){
            try {
                Claims claims = JwtManager.decodeJWT(token.split(" ")[1]);

                try (Connection con = DS.getConnection()) {
                //Verifier si login et mdp son dans base de donnée
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE users_login = ? AND users_pwd = ?");
                    ps.setString(1, claims.getIssuer().split(":")[0]);
                    ps.setString(2, claims.getIssuer().split(":")[1]);
                    ResultSet rs = ps.executeQuery();
                    // Si base de donnée connu, alors crée clé
                    if (rs.next()) {
                        return true;
                    }
                }
            } catch (Exception e) {
                return false;
            }
            return true;
        }
        return false;
    }
}
