package com.Employee.Emploee_Security.Enum;

import com.fasterxml.jackson.annotation.JsonGetter;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@AllArgsConstructor
//define a fixed set of predefined constants.
public enum Role {
    ADMIN(Set.of(Permessions.EMPLOYE_CREATE,
            Permessions.EMPLOYE_DELETE,
            Permessions.EMPLOYE_UPDATE,
            Permessions.EMPLOYE_READ)),
    MANAGER(Set.of(Permessions.EMPLOYE_DELETE,
            Permessions.EMPLOYE_UPDATE,
            Permessions.EMPLOYE_READ)),
    USER(Set.of(Permessions.EMPLOYE_READ,
            Permessions.EMPLOYE_DELETE));

    private final Set<Permessions> permessions;
}

