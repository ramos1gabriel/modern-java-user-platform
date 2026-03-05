package com.gabriel.nimbuscore.application.dto;

import com.gabriel.nimbuscore.domain.model.enums.RolesEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private String id;
    private String name;
    private String email;
    private List<RolesEnum> roles;
    private Boolean active;

    public UserResponse(String id, String name, String email, List<RolesEnum> roles) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.roles = roles;
    }
}
