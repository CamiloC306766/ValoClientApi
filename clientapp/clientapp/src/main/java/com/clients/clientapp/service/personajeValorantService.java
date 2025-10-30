package com.clients.clientapp.service;
import com.clients.clientapp.repository.PersonajeRepository;
import com.clients.clientapp.repository.ValorantResponse;
import com.clients.clientapp.repository.responsecl;
import com.clients.clientapp.model.personajeValorantModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.clients.clientapp.config.ValorantCharacterDTO;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class personajeValorantService {



    private final String API_URL = "https://valorant-api.com/v1/agents?isPlayableCharacter=true";

    @Autowired
    private WebClient webClient;

    @Autowired
    private PersonajeRepository PersonajeRepository;

    public responsecl getAllPersonajes(){
        return new responsecl(true, "Consulta exitosa", null, PersonajeRepository.findAll());
    }



    public responsecl getPersonajeByName(String nombre) {
        personajeValorantModel pj = PersonajeRepository.findByNombre(nombre);
        if (pj != null) {
            return new responsecl(true, "personaje encontrado", null, pj);

        }
        return new responsecl(false, "Personaje no encontrado", null, null);
    }

    public responsecl syncPersonajes(){
        try {
            LocalDateTime lastUpdate = PersonajeRepository.findLastUpdate();

            if(lastUpdate != null && lastUpdate.plusMinutes(5).isAfter(LocalDateTime.now())) {
                return new responsecl(false, "Actualizado hace menos de 5 minutos", null, null);
            }
            ValorantResponse response = webClient.get()
                    .uri(API_URL)//que URL le envio la peticion
                    .retrieve()//recojo la informacion de la api
                    .bodyToMono(ValorantResponse.class)//que objeto llega cuando la api responde
                    .block();//espera el resultado y lo convierte

            if (response == null || response.getData() == null) {
                return new responsecl(false, "Sin datos de la API", null, null);
            }

            List<personajeValorantModel> personajes = new ArrayList<>();

            for (ValorantCharacterDTO apiChar : response.getData()) {
                if (apiChar.getAbilities() == null || apiChar.getAbilities().size() < 2) continue;

                personajeValorantModel pj = personajeValorantModel.builder()
                        .nombre(apiChar.getDisplayName())
                        .ability1(apiChar.getAbilities().get(0).getDisplayName())
                        .ability2(apiChar.getAbilities().get(1).getDisplayName())
                        .description(apiChar.getDescription())
                        .build();

                personajes.add(pj);
            }

            PersonajeRepository.saveAll(personajes);

            return new responsecl(true, "Personajes importados", null, personajes);

        } catch (Exception e) {
            return new responsecl(false, "Error: " + e.getMessage(), null, null);
        }
    }

    public responsecl deletePersonaje(Long id){
        personajeValorantModel pj = PersonajeRepository.findById(id).orElse(null);

        if (pj == null) {
            return new responsecl(false, "no se encontro el personaje", null, null);
        }

        PersonajeRepository.delete(pj);

        return new responsecl(true, "personaje eliminadi", null, pj);


    }

}
