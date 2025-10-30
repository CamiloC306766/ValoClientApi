package com.clients.clientapp.repository;
import com.clients.clientapp.model.ClientModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<ClientModel, Long> {


    List<ClientModel> id(Long id);
}
