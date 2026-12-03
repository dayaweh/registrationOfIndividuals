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
    public String createUser(){
        return "User created";
    }


    // Show users for id (READ)
    @GetMapping("/listar/{id}")
    public UserModel listUsersById(@PathVariable Long id){

        // @PathVariable pega um valor que vem dentro da URL e coloca esse valor num parâmetro do metodo.

        return userService.listUsersById(id);
    }



    // modify user data (UPDATE)
    @PutMapping("/alterar") // Update
    public String modifyUserId(){
        return "Modify User for id";
    }

    // Remove User (DELETE)
    @DeleteMapping("/deletar") // Delete
    public String deleteUserId(){
        return "Delete User";
    }
}
