package Spring_Data_REST.repositories;

import Spring_Data_REST.entities.Client;
import Spring_Data_REST.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
