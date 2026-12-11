package dev.java.registrationOfIndividuals.Users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class UserService {

/*
    @Autowired
*/
    // Injetando o UserRepository
    private UserRepository userRepository;

    private UserMapper userMapper;

    @Autowired
    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Listar usuários
    public List<UserDTO> listUsers(){
        List<UserModel> usuarios = userRepository.findAll();
        return usuarios.stream()
                .map(userMapper::map)
                .collect(Collectors.toList());
    }

    // Listar usuários por ID
    public UserDTO listUsersById(Long id){
        Optional<UserModel> userForId = userRepository.findById(id);
        return userForId.map(userMapper::map).orElse(null);

        //se tiver usuário dentro do Optional, me devolve ele; se estiver vazio, me devolve null
    }

/*
    Optional<UserModel> é uma "caixa" que pode conter um UserModel ou estar vazia.
     É uma classe do Java (desde o Java 8) feita para deixar explícito que um valor
      pode não existir, em vez de devolver null.
*/


    // Criar usuario
    public UserDTO createUser(UserDTO userDTO){
       UserModel user = userMapper.map(userDTO);// equivalente ao: INSERT TO ... VALUES(???)

       user = userRepository.save(user);
       return userMapper.map(user);
    }


    // Update usuario
    public UserDTO modifyUserId(Long id, UserDTO userDTO){
        Optional<UserModel> userExisting = userRepository.findById(id);
        if(userExisting.isPresent()){
            UserModel userUpdate = userMapper.map(userDTO);
            userUpdate.setId(id);
            UserModel userSave = userRepository.save(userUpdate);
            return userMapper.map(userSave);
        }
        return null;
    }


    // Deletar usuario - tem que ser um metodo void
    public void  deleteUserId(Long id){
        userRepository.deleteById(id);
    }
}
