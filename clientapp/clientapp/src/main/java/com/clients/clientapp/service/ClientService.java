package com.clients.clientapp.service;
import com.clients.clientapp.repository.responsecl;
import com.clients.clientapp.model.ClientModel;
import com.clients.clientapp.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ClientService {

    @Autowired
    private ClientRepository ClientRepository;


    public responsecl GetAllClients() {
        List<ClientModel> resp = ClientRepository.findAll();
        return new responsecl(true, "Operacion exitosa", null, resp);
    }

    public responsecl GetClientById(Long id) {
        ClientModel resp = ClientRepository.findById(id).orElse(null);
        return new responsecl(true, "Operacion exitosa", null, resp);
    }

    public responsecl AddClient(ClientModel client) {
        ClientModel resp = ClientRepository.save(client);
        return new responsecl(true, "Operacion exitosa", null, resp);
    }

    public responsecl PutClient(ClientModel client) {
        // Verificar si existe el cliente en la base de datos
        ClientModel existingClient = ClientRepository.findById(client.getId()).orElse(null);

        if (existingClient == null) {
            return new responsecl(false, "Cliente no encontrado", null, null);
        }

        //Actualizar solo los campos que deseas permitir
        existingClient.setNombre(client.getNombre());
        existingClient.setEmail(client.getEmail());
        existingClient.setPassword(client.getPassword());

        // Guardar cambios
        ClientModel updated = ClientRepository.save(existingClient);

        return new responsecl(true, "Cliente actualizado correctamente", null, updated);
    }

    public responsecl DeleteClient(Long id) {
        ClientModel existingClient = ClientRepository.findById(id).orElse(null);
        if (existingClient == null) {
            return new responsecl(false, "Cliente no encontrado", null, null);
        }
        ClientRepository.delete(existingClient);
        return new responsecl(true, "Cliente eliminado correctamente", null, null);
    }




}
