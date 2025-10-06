package coding.interview.app.services;

import coding.interview.app.adapters.out.persistence.entities.Passenger;
import coding.interview.app.adapters.out.persistence.entities.Flight;
import coding.interview.app.domain.port.in.FlightService;
import coding.interview.app.domain.port.in.PassangerService;
import coding.interview.app.domain.port.out.PassagerRepository;
import coding.interview.app.adapters.in.web.dto.PassengerRequestDTO;
import coding.interview.app.domain.port.model.PassangerModel;
import coding.interview.app.adapters.out.persistence.mapper.PassangerMapper;
import org.springframework.stereotype.Service;

@Service
public class PassangerServiceImpl implements PassangerService {

    private final PassagerRepository passagerRepository;
    private final FlightService flightService;

    public PassangerServiceImpl(PassagerRepository passagerRepository, FlightService flightService) {
        this.passagerRepository = passagerRepository;
        this.flightService = flightService;
    }

    public PassangerModel save(PassengerRequestDTO passangerRequest) {
        Passenger passenger = new Passenger();
        passenger.setName(passangerRequest.name());
        passenger.setPhone(passangerRequest.phone());
        passenger.setEmail(passangerRequest.email());
        Passenger saved = passagerRepository.save(passenger);
        return PassangerMapper.toModel(saved);
    }

    public PassangerModel findById(Long id) {
        return passagerRepository.findById(id)
                .map(PassangerMapper::toModel)
                .orElse(null);
    }

    public void deleteById(Long id) {
        passagerRepository.deleteById(id);
    }

    public PassangerModel addFlightToPassenger(Long passengerId, Long flightId) {
        Passenger passenger = passagerRepository.findById(passengerId)
                .orElseThrow(() -> new RuntimeException("Passenger not found"));
        Flight flight = flightService.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        passenger.getFlights().add(flight);
        Passenger updated = passagerRepository.save(passenger);
        return PassangerMapper.toModel(updated);
    }
}
