package dto;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CommandeDTO extends GenericDTO{
    
    @JsonProperty("nom")
    private String UserNom;
    @JsonProperty("date")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date date;
    @JsonProperty("prix_final")
    private Double finalPrix;
    @JsonProperty("pizza")
    private List<PizzaDTO> commandePizza;

    public CommandeDTO(int id, String UserNom, Date date, Double finalPrix, List<PizzaDTO> commandePizza) {
        super(id);
        this.UserNom = UserNom;
        this.date = date;
        this.finalPrix = finalPrix;
        this.commandePizza = commandePizza;
    }

    public CommandeDTO() {
        super();
    }

    public int getId() {
        return super.getId();
    }

    public void setId(int id) {
        super.setId(id);
    }

    public String getUserNom() {
        return UserNom;
    }

    public void setUserNom(String UserNom) {
        this.UserNom = UserNom;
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

    public Double getFinalPrix() {
        return finalPrix;
    }

    public void setFinalPrix(Double finalPrix) {
        this.finalPrix = finalPrix;
    }
}
