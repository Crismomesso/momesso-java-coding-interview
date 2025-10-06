package coding.interview.app.domain.port.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PassangerModel {
    private Long id;
    private String name;
    private String email;
    @Builder.Default
    private Set<Long> flightIds = new HashSet<>();
}