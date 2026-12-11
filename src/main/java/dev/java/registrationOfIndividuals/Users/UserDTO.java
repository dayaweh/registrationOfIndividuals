package dev.java.registrationOfIndividuals.Users;

import dev.java.registrationOfIndividuals.Professions.ProfessionsModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {



    private Long id;
    private String name;
    private String email;
    private String imgUrl;
    private int age;
    private ProfessionsModel professions;
    private String rank;

}
