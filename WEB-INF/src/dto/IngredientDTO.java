package dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IngredientDTO extends GenericDTO {

    @JsonProperty("name")
    private String name;
    @JsonProperty("prix")
    private Double prix;

    public IngredientDTO() {
        super();
    }

    public IngredientDTO(Integer id, String name, Double prix) {
        super(id);
        this.name = name;
        this.prix = prix;
    }

    public int getId() {
        return super.getId();
    }

    public void setId(int id) {
        super.setId(id);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        return "IngredientDTO{" +
                "id=" + this.getId() +
                ", name='" + name + '\'' +
                ", prix=" + prix +
                '}';
    }
}
