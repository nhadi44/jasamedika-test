package com.jasamedika_test.hrapp.entity.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ProfileType {
    ADMIN("Admin"),
    HRD("HRD"),
    PEGAWAI("Pegawai");

    private final String displayName;

    public static ProfileType fromString(String value) {
        for (ProfileType type : ProfileType.values()) {
            if (type.name().equalsIgnoreCase(value) ||
                    type.displayName.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown profile type: " + value);
    }
}
