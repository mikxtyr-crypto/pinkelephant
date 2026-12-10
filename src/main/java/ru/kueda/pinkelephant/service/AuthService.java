package ru.kueda.pinkelephant.service;
import org.springframework.stereotype.Service;
import ru.kueda.pinkelephant.repository.UserRepository;

@Service
public class AuthService {
    private final UserRepository repo;
    
    public AuthService(UserRepository repo) { 
        this.repo = repo; 
    }
    
    public boolean check(String login, String password) {
        return repo.findByLogin(login)
            .map(u -> u.getPassword().equals(password))
            .orElse(false);
    }
}