package dev.java.registrationOfIndividuals.Users;

import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserModel map(UserDTO userDTO) {

        UserModel userModel = new UserModel();

        userModel.setId(userDTO.getId());
        userModel.setName(userDTO.getName());
        userModel.setEmail(userDTO.getEmail());
        userModel.setAge(userDTO.getAge());
        userModel.setImgUrl(userDTO.getImgUrl());
        userModel.setRank(userDTO.getRank());
        userModel.setProfessions(userDTO.getProfessions());
        return userModel;
    }

    public UserDTO map(UserModel userModel) {

        UserDTO userDTO = new UserDTO();

        userDTO.setId(userModel.getId());
        userDTO.setName(userModel.getName());
        userDTO.setEmail(userModel.getEmail());
        userDTO.setAge(userModel.getAge());
        userDTO.setImgUrl(userModel.getImgUrl());
        userDTO.setRank(userModel.getRank());
        userDTO.setProfessions(userModel.getProfessions());

        return userDTO;
    }
}
