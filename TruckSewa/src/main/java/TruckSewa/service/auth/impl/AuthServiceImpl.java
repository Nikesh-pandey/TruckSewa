package TruckSewa.service.auth.impl;

import TruckSewa.config.JwtService;
import TruckSewa.dto.request.auth.LoginRequest;
import TruckSewa.dto.request.auth.RegisterRequest;
import TruckSewa.dto.response.auth.AuthResponse;
import TruckSewa.entity.User;
import TruckSewa.enums.Role;
import TruckSewa.repository.UserRepository;
import TruckSewa.service.auth.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@AllArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public String register(RegisterRequest request){
        String encode=passwordEncoder.encode(request.getPassword());
        request.setPassword(encode);
        User user= new User();
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(Role.valueOf(request.getRole()));
        user.setActive(true);

        userRepository.save(user);
        return user.getName() + " " + "Detail saved Successfuly";
    }
@Override
    public AuthResponse login(LoginRequest loginRequest){
        Authentication auth=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        UserDetails userDetails= (UserDetails) auth.getPrincipal();
        String jwt=jwtService.generateToken(userDetails);

        User user = (User) userDetails;

        return new AuthResponse(jwt, user.getRole().name(), user.getName());

    }

}
