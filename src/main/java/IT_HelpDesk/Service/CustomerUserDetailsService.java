package IT_HelpDesk.Service;

import IT_HelpDesk.Entity.CustomUserDetails;
import IT_HelpDesk.Entity.User;
import IT_HelpDesk.Respository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomerUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomerUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {

        User user= userRepository.findByUserEmail(userEmail).orElseThrow(() -> new UsernameNotFoundException(userEmail));

        return new CustomUserDetails(user);
    }
}
