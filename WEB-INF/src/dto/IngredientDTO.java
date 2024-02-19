package src.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IngredientDTO {
    @JsonProperty("id")
    private Integer id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("prix")
    private Integer prix;

    public IngredientDTO() {
    }

    public IngredientDTO(Integer id, String name, Integer prix) {
        this.id = id;
        this.name = name;
        this.prix = prix;
    }

    public IngredientDTO(int id, String name) {
        this.id = id;
        this.name = name;
        this.prix = null;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPrix() {
        return prix;
    }

    public void setPrix(Integer prix) {
        this.prix = prix;
    }

    /*
     * public static void main(String[] args) {
     * List<String> list2 = Arrays.asList(new String[] { "lardons", "lardons" });
     * list2.add("chorizo");
     * }
     */
}
