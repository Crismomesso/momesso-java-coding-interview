package coding.interview.app.adapters.in.web;

import coding.interview.app.domain.port.model.PassangerModel;
import coding.interview.app.adapters.in.web.dto.PassengerRequestDTO;
import coding.interview.app.domain.port.in.PassangerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.Set;

@RestController
@RequestMapping("/passanger")
public class PassengerController {

    private final PassangerService passegerService;

    public PassengerController(PassangerService passegerService) {
        this.passegerService = passegerService;
    }

    @PostMapping
    public ResponseEntity<PassangerModel> save(@Valid @RequestBody PassengerRequestDTO request) {
        PassangerModel passanger = passegerService.save(request);
        return ResponseEntity.created(null).body(passanger);
    }

    @PostMapping("/{passangerId}/flight/{flightId}")
    public ResponseEntity<PassangerModel> addFlightToPassenger(
            @PathVariable Long passangerId,
            @PathVariable Long flightId) {
        PassangerModel passanger = passegerService.addFlightToPassenger(passangerId, flightId);
        return ResponseEntity.ok(passanger);
    }

    @GetMapping("/{passangerId}/flights")
    public ResponseEntity<Set<Long>> getPassengerFlights(@PathVariable Long passangerId) {
        PassangerModel passanger = passegerService.findById(passangerId);
        if (passanger == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(passanger.getFlightIds());
    }
}
