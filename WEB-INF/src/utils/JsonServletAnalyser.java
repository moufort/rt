package utils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import jakarta.servlet.http.HttpServletResponse;

public class JsonServletAnalyser {

    private ObjectMapper mapper;
    private JsonNode rootNode;

    private HttpServletResponse resp;

    public JsonServletAnalyser(Object obj, HttpServletResponse resp) {
        this.mapper = new ObjectMapper();
        this.resp = resp;
        try {
            String jsonString = mapper.writeValueAsString(obj);
            this.rootNode = mapper.readTree(jsonString);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }

    public void send() {
        try {
            this.resp.setContentType("application/json");
            this.resp.setCharacterEncoding("UTF-8");
            if (this.rootNode.size() <= 0) 
                resp.sendError(405, "No data found, please check your request");
            else this.resp.getWriter().write(mapper.writeValueAsString(rootNode));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public JsonServletAnalyser filter(String... keysToKeep) {
            if (rootNode != null && keysToKeep != null && keysToKeep.length > 0) {
                filterNode(rootNode, keysToKeep);
            }
            return this;
        }

    private void filterNode(JsonNode node, String[] keysToKeep) {
        Iterator<String> fieldNames = node.fieldNames();
        List<String> fieldNamesCopy = new ArrayList<>();
        
        while (fieldNames.hasNext()) {
            fieldNamesCopy.add(fieldNames.next());
        }

        for (String fieldName : fieldNamesCopy) {
            if (!isKeyInArray(fieldName, keysToKeep)) {
                ((ObjectNode) node).remove(fieldName);
            } else {
                JsonNode childNode = node.get(fieldName);
                if (childNode != null && childNode.isObject()) {
                    filterNode(childNode, keysToKeep);
                }
            }
        }
    }


    private boolean isKeyInArray(String key, String[] array) {
        for (String element : array) {
            if (element.equals(key)) {
                return true;
            }
        }
        return false;
    }
}
