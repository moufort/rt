package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import dao.IGenericDAO;
import exceptions.APITPathResquestParseException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.DS;
import utils.APIPathRequest;
import utils.JsonBuilder;

public abstract class GenericRestAPI<T> extends HttpServlet {
    protected IGenericDAO<T> db;
    protected APIPathRequest apiPathRequest;

    private String entity;

    @Override
    public void init() throws ServletException {
        DS.attachContext(this.getServletContext());
        this.entity = this.getClass().getSimpleName().replace("RestAPI", "").toLowerCase();
        super.init();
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
            
            if (obj == null)
                resp.sendError(404);

            if (filter != null) 
                new JsonBuilder(obj, resp).filter(filter).send();
            else 
                new JsonBuilder(obj, resp).send();
        } catch (APITPathResquestParseException e) {
            resp.sendError(400);
            return;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String data;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()))) {
            data = reader.readLine();
        }
        T obj = parseData(data);
        if (db.save(obj)) {
            resp.setStatus(201);
        } else {
            resp.sendError(400);
        }
        new JsonBuilder(obj, resp).send();
    }

    public String getEntity() {
        return this.entity;
    }

    protected abstract T parseData(String data);
}
