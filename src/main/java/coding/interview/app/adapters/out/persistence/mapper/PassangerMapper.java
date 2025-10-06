package coding.interview.app.adapters.out.persistence.mapper;

import coding.interview.app.adapters.out.persistence.entities.Passenger;
import coding.interview.app.adapters.out.persistence.entities.Flight;
import coding.interview.app.domain.port.model.PassangerModel;

import java.util.stream.Collectors;

public class PassangerMapper {

    public static PassangerModel toModel(Passenger passenger) {
        if (passenger == null) return null;
        return PassangerModel.builder()
                .id(passenger.getId())
                .name(passenger.getName())
                .email(passenger.getEmail())
                .flightIds(passenger.getFlights() == null ?
                    new java.util.HashSet<>() :
                    passenger.getFlights().stream()
                        .map(Flight::getId)
                        .collect(Collectors.toSet()))
                .build();
    }
}
