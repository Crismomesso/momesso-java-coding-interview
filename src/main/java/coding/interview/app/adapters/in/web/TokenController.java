package coding.interview.app.adapters.in.web;

import coding.interview.app.adapters.config.security.JwtProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TokenController {

    private final JwtProvider jwtProvider;

    public TokenController(JwtProvider jwtProvider) {
        this.jwtProvider = jwtProvider;
    }

    @GetMapping("/api/token")
    public Map<String, String> token() {
        String token = jwtProvider.generateMockToken("swagger-user");
        return Map.of("token", token);
    }
}
