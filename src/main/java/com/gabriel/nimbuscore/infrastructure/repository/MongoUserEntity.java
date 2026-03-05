package com.gabriel.nimbuscore.infrastructure.repository;

import com.gabriel.nimbuscore.domain.model.enums.RolesEnum;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "users")
@Getter
@Setter
@NoArgsConstructor
public class MongoUserEntity {

        @Id
        private String id;
        private String name;
        private String email;
        private String password;
        private List<RolesEnum> roles;
        private Boolean active;
        private LocalDateTime createdAt;

        public MongoUserEntity(String id, String name, String email, String password, List<RolesEnum> roles, Boolean active, LocalDateTime createdAt) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.password = password;
            this.roles = roles;
            this.active = active;
            this.createdAt = createdAt;
        }
}
