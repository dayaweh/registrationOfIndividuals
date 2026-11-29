package dev.java.registrationOfIndividuals.Professions;


import dev.java.registrationOfIndividuals.Users.UserModel;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("profissoes")
public class ProfessionsController {

    @GetMapping("/listar")
    public String  allProfession(){
        return "Professions";
    }

    @PostMapping("/criar")
    public String createProfession(){
        return "Profession created";
    }


    @PutMapping("/alterar")
    public String modifyProfession(){
        return "Profession modified";
    }


    @DeleteMapping("/deletar")
    public String deleteProfession(){
        return "Profession deleted";
    }


}
