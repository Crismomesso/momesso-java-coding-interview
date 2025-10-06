package coding.interview.app.domain.port.in;

import coding.interview.app.adapters.in.web.dto.UpdateFlightRequestDTO;
import coding.interview.app.adapters.out.persistence.entities.Flight;

import java.util.List;
import java.util.Optional;

public interface FlightService {
    List<Flight> findAll();

    Optional<Flight> findById(Long id);

    Flight save(UpdateFlightRequestDTO flight);
}