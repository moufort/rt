package dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PizzaDTO {

    @JsonProperty("pizza_id")
    private int id;
    @JsonProperty("pizza_nom")
    private String nom;
    @JsonProperty("pizza_pates")
    private String pates;
    @JsonProperty("pizza_prix")
    private int prix;
    @JsonProperty("pizza_Ingredients")
    private List<IngredientDTO> ingredients;
    
    public PizzaDTO(int id, String nom, String pates, int prix, List<IngredientDTO> ingredients) {
        this.id = id;
        this.nom = nom;
        this.pates = pates;
        this.prix = prix;
        this.ingredients = ingredients;
    }

    public PizzaDTO(){}

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPates() {
        return pates;
    }

    public void setPates(String pates) {
        this.pates = pates;
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public List<IngredientDTO> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<IngredientDTO> ingredients) {
        this.ingredients = ingredients;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
