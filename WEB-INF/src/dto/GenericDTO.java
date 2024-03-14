package dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GenericDTO {
    @JsonProperty("id")
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public GenericDTO(int id) {
        this.id = id;
    }

    public GenericDTO() {
    }
}
