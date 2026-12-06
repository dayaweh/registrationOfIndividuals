package dev.java.registrationOfIndividuals.Professions;

import dev.java.registrationOfIndividuals.Users.UserModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfessionsService {

    private final ProfessionsRepository professionsRepository;

    public ProfessionsService(ProfessionsRepository professionsRepository) {
        this.professionsRepository = professionsRepository;
    }

    // listar profissões
    public List<ProfessionsModel> listProfession(){
        return professionsRepository.findAll();
    }


    // listar profissões Id
    public ProfessionsModel listProfessionById(Long id){
        Optional<ProfessionsModel> professionForId = professionsRepository.findById(id);
        return professionForId.orElse(null);
    }

    // criar profissoes
    public ProfessionsModel createProfession(ProfessionsModel profession){
        return professionsRepository.save(profession);
    }


    // Deletar profissões
    public void deleteProfessionId(Long id){
        professionsRepository.deleteById(id);
    }
}
