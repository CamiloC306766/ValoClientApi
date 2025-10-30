package com.clients.clientapp.controller.client;
import com.clients.clientapp.model.ClientModel;
import com.clients.clientapp.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.clients.clientapp.repository.responsecl;


@RestController
@RequestMapping("clients")

public class ClientController {
    @Autowired
    private ClientService clientService;

    @GetMapping
    public responsecl GetAllClients() {
        return clientService.GetAllClients();
    }

    @GetMapping("/get/{id}")
    public responsecl GetClientById(@PathVariable Long id) {
        return clientService.GetClientById(id);
    }

    @PostMapping("/post")
    public responsecl AddClient(@RequestBody ClientModel client) {
        return clientService.AddClient(client);
    }

    @PutMapping("/put")
    public responsecl PutClient(@RequestBody ClientModel client) {
        return clientService.PutClient(client);
    }

    @DeleteMapping("/delete/{id}")
    public responsecl DeleteClient(@PathVariable Long id) {
        return clientService.DeleteClient(id);
    }

}
