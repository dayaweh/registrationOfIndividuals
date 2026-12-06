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

    @GetMapping("/listar/{id}")
    public ProfessionsModel listProfessionId(@PathVariable Long id){
        return professionsService.listProfessionById(id);
    }

    @PostMapping("/criar")
    public ProfessionsModel createProfession(@RequestBody ProfessionsModel professionsModel){
        return professionsService.createProfession(professionsModel);
    }


    @PutMapping("/alterar")
    public String modifyProfession(){
        return "Profession modified";
    }


    @DeleteMapping("/deletar/{id}")
    public void deleteProfessionId(@PathVariable Long id){
        professionsService.deleteProfessionId(id);
    }


}
