package dev.java.registrationOfIndividuals.Users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/User")
/*
* Define um prefixo de URL para todos os métodos da classe. Como o seu está vazio,
* o prefixo é a raiz /. Se você escrevesse @RequestMapping("/users"),
* o metodo /welcome passaria a ser /users/welcome. É útil para agrupar os endpoints
*  de um mesmo recurso.
*
* */
public class UserController {

    // Injetando o UserService

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/welcome")  // routes
    public String boasVindas(){
        return "Welcome to SpringBoot";
    }


    // Show users (READ)
    @GetMapping("/listar")
    public ResponseEntity<List<UserDTO>> listUsers(){
        List<UserDTO> users =  userService.listUsers();
        return ResponseEntity.ok(users);
    }


    // add User (CREATE)
    @PostMapping("/criar") // @PostMapping Annotation create
    public ResponseEntity<String> createUser(@RequestBody UserDTO userDTO){

        // @RequestBody: @RequestBody pega o corpo da requisição HTTP, que normalmente é um JSON, e transforma esse corpo num objeto Java.
        // Ou seja, ele vai pegar o objeto java UserModel, que por sua vez tem os atributos/colunas e transformar em JSON
        //É a desserialização que você viu lá no começo: o Spring, usando a biblioteca Jackson, converte o JSON em objeto automaticamente.

        UserDTO user =  userService.createUser(userDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("User created successfully " + user.getName() + "(ID): " + user.getId());
    }


    // Show users for id (READ)
    @GetMapping("/listar/{id}")
    public ResponseEntity<?> listUsersById(@PathVariable Long id){

        // ResponseEntity<?> - Utilizando Generics para poder retornar ou a mensagem, ou seja, uma String ou um Json

        // @PathVariable pega um valor que vem dentro da URL e coloca esse valor num parâmetro do metodo.

        UserDTO user =  userService.listUsersById(id);

        if( user != null){
            return ResponseEntity.ok(user);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found " + id);
        }

    }



    // modify user data (UPDATE)
    @PutMapping("/alterar/{id}") // Update
    public ResponseEntity<?> modifyUserId(@PathVariable Long id,  @RequestBody UserDTO userUpdate){

        UserDTO user =  userService.modifyUserId(id, userUpdate);

        if(user != null){
            return ResponseEntity.ok(user);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found " + id);
        }

    }


    // Remove User (DELETE)
    @DeleteMapping("/deletar/{id}") // Delete
    public ResponseEntity<String> deleteUserId(@PathVariable Long id){

        if(userService.listUsersById(id) != null){
            userService.deleteUserId(id);
            return ResponseEntity.ok("User deleted successfully");
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }


        /*

            ResponseEntity é a classe do Spring (org.springframework.http.ResponseEntity) que
            representa a resposta HTTP completa: o corpo, o status code e os headers. Em vez
            de devolver só o dado, o metodo do controller devolve a resposta inteira, e você
            controla cada parte dela.

            Sem ResponseEntity, o Spring decide o status sozinho (quase sempre 200 OK):

        */

    }
}
