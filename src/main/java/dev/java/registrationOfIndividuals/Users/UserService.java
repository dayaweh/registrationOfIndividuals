package dev.java.registrationOfIndividuals.Users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class UserService {

/*
    @Autowired
*/
    // Injetando o UserRepository
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserModel> listUsers(){
        return  userRepository.findAll(); // Equivalente ao SELECT FROM *
    }

    public List<UserModel> listUsersById(){
        return userRepository;
    }
}
