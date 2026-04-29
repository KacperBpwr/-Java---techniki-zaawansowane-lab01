package pl.edu.pwr.ztjlab06.lab06.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.edu.pwr.ztjlab06.lab06.entity.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {
    List<Client> findBySurnameContainingIgnoreCase(String surname);
}
