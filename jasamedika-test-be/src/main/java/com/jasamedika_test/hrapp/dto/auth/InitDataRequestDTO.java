package com.jasamedika_test.hrapp.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InitDataRequestDTO {
    private String namaAdmin;
    private String perusahaan;
}
