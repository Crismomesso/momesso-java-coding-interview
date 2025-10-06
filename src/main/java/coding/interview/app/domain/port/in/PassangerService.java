package coding.interview.app.domain.port.in;

import coding.interview.app.adapters.in.web.dto.PassengerRequestDTO;
import coding.interview.app.domain.port.model.PassangerModel;

public interface PassangerService {
    PassangerModel save(PassengerRequestDTO passangerRequest);
    PassangerModel findById(Long id);
    void deleteById(Long id);
    PassangerModel addFlightToPassenger(Long passengerId, Long flightId);
}