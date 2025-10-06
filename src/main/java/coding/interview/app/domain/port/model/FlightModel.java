package coding.interview.app.domain.port.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FlightModel {
    private Long id;
    private String code;
    private String origin;
    private String destination;
    @Builder.Default
    private Set<Long> passengerIds = new HashSet<>();
}
