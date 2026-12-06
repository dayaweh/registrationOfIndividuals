package dev.java.registrationOfIndividuals.Professions;


import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("profissoes")
public class ProfessionsController {

    private final ProfessionsService professionsService;

    public ProfessionsController(ProfessionsService professionsService) {
        this.professionsService = professionsService;
    }

    @GetMapping("/listar")
    public List<ProfessionsModel> listProfession(){
        return professionsService.listProfession();
    }

    @PostMapping("/criar")
    public ProfessionsModel createProfession(@RequestBody ProfessionsModel professionsModel){
        return professionsService.createProfession(professionsModel);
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
