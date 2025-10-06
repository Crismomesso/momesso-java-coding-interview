package coding.interview.app.adapters.in.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.groups.Default;
import jakarta.validation.constraints.Email;

public record PassengerRequestDTO(
    @NotNull(message = "Name is required", groups = Default.class)
    String name,
    @NotNull(message = "Email is required", groups = Default.class)
    @Email(message = "Email should be valid")
    String email,
    @NotNull(message = "Phone is required", groups = Default.class)
    @Pattern(regexp = "\\d+", message = "Phone must contain only numbers")
    String phone
) {}