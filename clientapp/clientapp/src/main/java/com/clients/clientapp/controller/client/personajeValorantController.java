package com.clients.clientapp.controller.client;
import com.clients.clientapp.service.personajeValorantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.clients.clientapp.repository.responsecl;



@RestController
@RequestMapping("valorantpjs")
public class personajeValorantController {

    @Autowired
    private personajeValorantService personajeValorantService;

    @GetMapping
    public responsecl GetAllPersonajeValorant() {
        try{
            return personajeValorantService.getAllPersonajes();
        }catch(Exception e){
            throw new RuntimeException(e);
        }

    }

    @GetMapping("/get/{nombre}")
    public responsecl GetPersonajeByName(@PathVariable String nombre) {
        try{
            return personajeValorantService.getPersonajeByName(nombre);
        }
        catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/sync")
    public responsecl syncPersonajes() {
        try{
            return personajeValorantService.syncPersonajes();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @DeleteMapping("/delete/{id}")
    public responsecl deletePersonaje(@PathVariable Long id) {
        try{
            return personajeValorantService.deletePersonaje(id);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

}
