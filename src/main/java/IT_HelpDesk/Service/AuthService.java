package IT_HelpDesk.Service;

import IT_HelpDesk.DTO.LoginDto;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;


    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // JWT based Auth service

    public String login(LoginDto login){

        Authentication authentication =authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(login.getUserEmail(), login.getPassword()));

        //Get UserDetails from the authentication object.
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        //Generate the token.
        String token = jwtService.generateToken(userDetails);
        return token;

    }
}
