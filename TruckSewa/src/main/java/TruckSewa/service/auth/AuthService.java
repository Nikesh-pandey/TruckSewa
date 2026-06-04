package TruckSewa.service.auth;

import TruckSewa.dto.request.auth.LoginRequest;
import TruckSewa.dto.request.auth.RegisterRequest;
import TruckSewa.dto.response.auth.AuthResponse;

public interface AuthService {

    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}