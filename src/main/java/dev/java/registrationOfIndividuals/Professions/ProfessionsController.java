package dev.java.registrationOfIndividuals.Professions;


import dev.java.registrationOfIndividuals.Users.UserModel;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("profissoes")
public class ProfessionsController {

    @GetMapping("/allProfession")
    public String  allProfession(){
        return "Professions";
    }

    @PostMapping("/criar")
    public String createProfession(){
        return "Profession created";
    }


    @PutMapping("/modify")
    public String modifyProfession(){
        return "Profession modified";
    }


    @DeleteMapping("/delete")
    public String deleteProfession(){
        return "Profession deleted";
    }


}
