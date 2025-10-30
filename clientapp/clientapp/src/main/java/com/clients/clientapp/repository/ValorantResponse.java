package com.clients.clientapp.repository;
import com.clients.clientapp.config.ValorantCharacterDTO;
import lombok.Data;

@Data
public class ValorantResponse {
    private Integer status;
    private ValorantCharacterDTO[] data;


}
