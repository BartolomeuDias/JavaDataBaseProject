package repositories;

import java.util.List;

import entities.Client;

public interface ClientRepository {
	void save(Client client);
    Client findById(Integer id);
    List<Client> findAll(); 
    void update(Client client); 
    void deleteById(Integer id);
}
