package pl.edu.pwr.ztjlab06.lab06.service;

import org.springframework.stereotype.Service;
import pl.edu.pwr.ztjlab06.lab06.entity.Client;
import pl.edu.pwr.ztjlab06.lab06.entity.Role;
import pl.edu.pwr.ztjlab06.lab06.repo.ClientRepository;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client createClient(String name, String surname, Role role) {
        Client client = new Client();
        client.setName(name);
        client.setSurname(surname);
        client.setRole(role);

        return clientRepository.save(client);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public List<Client> findBySurname(String surname) {
        return clientRepository.findBySurnameContainingIgnoreCase(surname);
    }

    public Client getById(Long clientId) {
        return clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono klienta."));
    }

    public Client updateClient(Long clientId, String name, String surname, Role role) {
        Client client = getById(clientId);
        client.setName(name);
        client.setSurname(surname);
        client.setRole(role);

        return clientRepository.save(client);
    }

    public void deleteClient(Long clientId) {
        if (!clientRepository.existsById(clientId)) {
            throw new IllegalArgumentException("Nie znaleziono klienta.");
        }

        clientRepository.deleteById(clientId);
    }
}
