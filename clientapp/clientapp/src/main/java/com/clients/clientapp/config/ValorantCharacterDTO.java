package com.clients.clientapp.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class ValorantCharacterDTO {

    @JsonProperty("displayName")
    private String displayName;

    @JsonProperty("description")
    private String description;

    @JsonProperty("abilities")
    private List<Ability> abilities;

    @Data
    public static class Ability {
        @JsonProperty("displayName")
        private String displayName;
    }
}
