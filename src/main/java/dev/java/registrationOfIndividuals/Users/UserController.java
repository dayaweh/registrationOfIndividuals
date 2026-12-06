package dev.java.registrationOfIndividuals.Users;

import org.springframework.beans.factory.annotation.Autowired;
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

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/welcome")  // routes
    public String boasVindas(){
        return "Welcome to SpringBoot";
    }


    // Show users (READ)
    @GetMapping("/listar")
    public List<UserModel> listUsers(){
        return userService.listUsers();
    }

    // add User (CREATE)
    @PostMapping("/criar") // @PostMapping Annotation create
    public UserModel createUser(@RequestBody UserModel userModel){

        // @RequestBody: @RequestBody pega o corpo da requisição HTTP, que normalmente é um JSON, e transforma esse corpo num objeto Java.
        // Ou seja, ele vai pegar o objeto java UserModel, que por sua vez tem os atributos/colunas e transformar em JSON
        //É a desserialização que você viu lá no começo: o Spring, usando a biblioteca Jackson, converte o JSON em objeto automaticamente.

        return userService.createUser(userModel);
    }


    // Show users for id (READ)
    @GetMapping("/listar/{id}")
    public UserModel listUsersById(@PathVariable Long id){

        // @PathVariable pega um valor que vem dentro da URL e coloca esse valor num parâmetro do metodo.

        return userService.listUsersById(id);
    }



    // modify user data (UPDATE)
    @PutMapping("/alterar/{id}") // Update
    public UserModel modifyUserId(@PathVariable Long id,  @RequestBody UserModel userUpdate){
        return userService.modifyUserId(id,userUpdate);
    }


    // Remove User (DELETE)
    @DeleteMapping("/deletar/{id}") // Delete
    public void deleteUserId(@PathVariable Long id){
        userService.deleteUserId(id);
    }
}
