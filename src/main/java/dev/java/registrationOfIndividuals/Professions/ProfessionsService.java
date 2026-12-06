package dev.java.registrationOfIndividuals.Professions;

import org.springframework.stereotype.Service;

import java.util.List;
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

    // criar profissoes
    public ProfessionsModel createProfession(ProfessionsModel profession){
        return professionsRepository.save(profession);
    }
}
