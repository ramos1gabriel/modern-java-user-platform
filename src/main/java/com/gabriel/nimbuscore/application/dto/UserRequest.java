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
public class UserRequest {
    private String name;
    private String email;
    private String password;
    private List<RolesEnum> roles;
    private Boolean active;
}
