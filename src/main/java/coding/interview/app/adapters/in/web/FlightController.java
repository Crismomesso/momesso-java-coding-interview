package coding.interview.app.adapters.in.web;

import coding.interview.app.adapters.out.persistence.entities.Flight;
import coding.interview.app.adapters.in.web.dto.UpdateFlightRequestDTO;
import coding.interview.app.domain.port.in.FlightService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping
    public List<Flight> getAllFlights() {
        return flightService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        Optional<Flight> flight = flightService.findById(id);
        return flight.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Flight> updateFlight(@PathVariable Long id, @RequestBody UpdateFlightRequestDTO request) {
        Optional<Flight> flight = flightService.findById(id);
        if (flight.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        flightService.save(request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<Flight> createFlight(@RequestBody UpdateFlightRequestDTO request) {
        Flight createdFlight = flightService.save(request);
        return ResponseEntity.status(201).body(createdFlight);
    }
}
