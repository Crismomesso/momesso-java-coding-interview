package coding.interview.app.adapters.in.web.dto;

public record UpdateFlightRequestDTO(
        Long id,
        String code,
        String origin,
        String destination,
        String status
) {
}
