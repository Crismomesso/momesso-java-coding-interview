package coding.interview.app.domain.port.out;

import coding.interview.app.adapters.out.persistence.entities.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
}
