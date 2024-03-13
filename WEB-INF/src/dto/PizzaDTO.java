package dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PizzaDTO extends GenericDTO {

    @JsonProperty("nom")
    private String nom;
    @JsonProperty("pate")
    private String pates;
    @JsonProperty("prix")
    private int prix;
    @JsonProperty("ingredients")
    private List<IngredientDTO> ingredients;
    
    public PizzaDTO(int id, String nom, String pates, int prix, List<IngredientDTO> ingredients) {
        super(id);
        this.nom = nom;
        this.pates = pates;
        this.prix = prix;
        this.ingredients = ingredients;
    }

    public PizzaDTO(){
        super();
    }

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
        return super.getId();
    }

    public void setId(int id) {
        super.setId(id);
    }
}
