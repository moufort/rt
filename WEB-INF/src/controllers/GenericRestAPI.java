package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.IGenericDAO;
import exceptions.APITPathResquestParseException;
import exceptions.APITPathResquestParseStringThreePositionDetectedException;
import io.jsonwebtoken.Claims;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.DS;
import utils.APIPathRequest;
import utils.JsonServletAnalyser;
import utils.JwtManager;

public abstract class GenericRestAPI<T> extends HttpServlet {
    protected IGenericDAO<T> db;
    protected APIPathRequest apiPathRequest;
    protected Class<T> type;
    private String entity;

    @Override
    public void init() throws ServletException {
        DS.attachContext(this.getServletContext());
        this.entity = this.getClass().getSimpleName().replace("RestAPI", "").toLowerCase();
        super.init();
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String method = req.getMethod();
       
        if (method.equals("GET")) {
            doGet(req, resp);
        } else if (method.equals("POST")) {
            doPost(req, resp);
        } else if (method.equals("DELETE")) {
            doDelete(req, resp);
        } else if (method.equals("PATCH")) {
            doPatch(req, resp);
        } else if (method.equals("PUT")) {
            doPut(req, resp);
        } else {
            resp.sendError(405);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
                System.out.println("path : " + req.getPathInfo());
        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());
        
        try {
            this.apiPathRequest.parse();
            Object obj = null;
            String filter = null;
            if (this.apiPathRequest.haveAllParams()) {
                obj = db.findByID(this.apiPathRequest.getID());
                filter = this.apiPathRequest.getColumnInfo();      
            }
            if (this.apiPathRequest.haveOnlyIDAndEntity()) 
                obj = db.findByID(this.apiPathRequest.getID());
            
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
        } catch (APITPathResquestParseException | APITPathResquestParseStringThreePositionDetectedException e) {
            resp.sendError(400);
            return;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        PrintWriter out = resp.getWriter();
        if(!verifyToken(req)) out.println("<META HTTP-EQUIV=\"Refresh\" CONTENT=\"0; URL='/users/token'\">");

        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()))) {
            this.apiPathRequest.parse();
            String data = reader.readLine();
            T obj = parseData(data);
            
            if (db.save(obj)) {
                resp.setStatus(201);
            } else {
                resp.sendError(400);
                return;
            }

            new JsonServletAnalyser(obj, resp).send();
        } catch (APITPathResquestParseException | APITPathResquestParseStringThreePositionDetectedException e) {
            resp.sendError(400);
            return;
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        PrintWriter out = resp.getWriter();
        if(!verifyToken(req)) out.println("<META HTTP-EQUIV=\"Refresh\" CONTENT=\"0; URL='/users/token'\">");
        
        System.out.println(req.getPathInfo());
        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());

        try {
            this.apiPathRequest.parse();
            T obj = db.findByID(this.apiPathRequest.getID());
            if (db.delete(this.apiPathRequest.getID())) {
                resp.setStatus(200);
            } else {
                resp.sendError(405);
                return;
            }
            new JsonServletAnalyser(obj, resp).send();
        } catch (APITPathResquestParseException | APITPathResquestParseStringThreePositionDetectedException e) {
            resp.sendError(400);
            return;
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        PrintWriter out = resp.getWriter();
        if(!verifyToken(req)) out.println("<META HTTP-EQUIV=\"Refresh\" CONTENT=\"0; URL='/users/token'\">");

        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());

        try {
            this.apiPathRequest.parse();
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
        } catch (APITPathResquestParseException | APITPathResquestParseStringThreePositionDetectedException e) {
            resp.sendError(400);
            return;
        }
    }

    protected void doPatch(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        
        PrintWriter out = resp.getWriter();
        if(!verifyToken(req)) out.println("<META HTTP-EQUIV=\"Refresh\" CONTENT=\"0; URL='/users/token'\">");
        
        System.out.println(req.getPathInfo());
        this.apiPathRequest = new APIPathRequest(this.entity ,req.getPathInfo());

        try {
            this.apiPathRequest.parse();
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
        } catch (APITPathResquestParseException | APITPathResquestParseStringThreePositionDetectedException e) {
            resp.sendError(400);
            return;
        }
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

    private boolean verifyToken(HttpServletRequest req){
        String token = req.getHeader("Authorization");
        if( token != null){
            try {
                JwtManager.decodeJWT(token);
            } catch (Exception e) {
                return false;
            }
            return true;
        }
        return false;
    }
}
