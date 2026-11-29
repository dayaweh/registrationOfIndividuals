package dev.java.registrationOfIndividuals.Users;

import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/welcome")  // routes
    public String boasVindas(){
        return "Welcome to SpringBoot";
    }


    // Show users (READ)
    @GetMapping("/listar")
    public String showALlUsers(){
        return "Show all users";
    }

    // add User (CREATE)
    @PostMapping("/criar") // @PostMapping Annotation create
    public String createUser(){
        return "User created";
    }


    // Show users for id (READ)
    @GetMapping("/listarId")
    public String showALlUsersId(){
        return "Show all users id";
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
