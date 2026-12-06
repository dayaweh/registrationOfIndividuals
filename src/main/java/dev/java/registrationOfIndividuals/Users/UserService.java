package dev.java.registrationOfIndividuals.Users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    // Listar usuários
    public List<UserModel> listUsers(){
        return  userRepository.findAll(); // Equivalente ao SELECT FROM *
    }

    // Listar usuários por ID
    public UserModel listUsersById(Long id){
        Optional<UserModel> userForId = userRepository.findById(id);
        return userForId.orElse(null);

        //se tiver usuário dentro do Optional, me devolve ele; se estiver vazio, me devolve null
    }

/*
    Optional<UserModel> é uma "caixa" que pode conter um UserModel ou estar vazia.
     É uma classe do Java (desde o Java 8) feita para deixar explícito que um valor
      pode não existir, em vez de devolver null.
*/


    // Criar usuario
    public UserModel createUser(UserModel user){
        return userRepository.save(user); // equivalente ao: INSERT TO ... VALUES(???)
    }


    // Update usuario
    public UserModel modifyUserId(Long id, UserModel userUpdate){
        if(userRepository.existsById(id)){
            userUpdate.setId(id);
            return userRepository.save(userUpdate);
        }else {
            return null;
        }
    }


    // Deletar usuario - tem que ser um metodo void
    public void  deleteUserId(Long id){
        userRepository.deleteById(id);
    }
}
