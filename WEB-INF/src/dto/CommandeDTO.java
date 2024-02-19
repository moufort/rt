package src.dto;

import java.util.Date;
import java.util.List;

public class CommandeDTO {
    
    private int id;
    private String nom;
    private Date date;
    private List<PizzaDTO> commandePizza;

    public CommandeDTO(int id, String nom, Date date, List<PizzaDTO> commandePizza) {
        this.id = id;
        this.nom = nom;
        this.date = date;
        this.commandePizza = commandePizza;
    }

    public CommandeDTO() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<PizzaDTO> getCommandePizza() {
        return commandePizza;
    }

    public void setCommandePizza(List<PizzaDTO> commandePizza) {
        this.commandePizza = commandePizza;
    }
}
