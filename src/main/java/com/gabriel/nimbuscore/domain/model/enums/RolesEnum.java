package com.gabriel.nimbuscore.domain.model.enums;

import lombok.Getter;

@Getter
public enum RolesEnum {
    ADMIN("ROLE_ADMIN", "Administrador"),
    USER("ROLE_USER", "Usuário"),
    AUDITOR("ROLE_AUDITOR", "Auditor");

    private final String valor;
    private final String descricao;

    RolesEnum(String valor, String descricao) {
        this.valor = valor;
        this.descricao = descricao;
    }

}
