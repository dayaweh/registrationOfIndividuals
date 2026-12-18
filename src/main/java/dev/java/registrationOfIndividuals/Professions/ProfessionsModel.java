package dev.java.registrationOfIndividuals.Professions;

import com.fasterxml.jackson.annotation.JsonIgnore;
import dev.java.registrationOfIndividuals.Users.UserModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name="tb_professions")
@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString(exclude ="user")

public class ProfessionsModel {



    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long professionId;
    private String profession;
    private boolean professionStatus;

    // Uma profissão pode ter vários usuários
    @OneToMany(mappedBy = "professions")
    @JsonIgnore
    private List<UserModel> user;


}
