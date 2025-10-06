package coding.interview.app.services;

import coding.interview.app.adapters.in.web.dto.UpdateFlightRequestDTO;
import coding.interview.app.adapters.out.persistence.entities.Flight;
import coding.interview.app.domain.port.in.FlightService;
import coding.interview.app.domain.port.out.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlightServiceImpl implements FlightService {
    private FlightRepository flightRepository;

    public FlightServiceImpl(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public List<Flight> findAll() {
        return flightRepository.findAll();
    }

    public Optional<Flight> findById(Long id) {
        return flightRepository.findById(id);
    }

    public Flight save(UpdateFlightRequestDTO request) {
        Flight flight = new Flight();
        flight.setId(request.id());
        flight.setCode(request.code());
        flight.setOrigin(request.origin());
        flight.setDestination(request.destination());
        flight.setStatus(request.status());
        return flightRepository.save(flight);
    }
}
