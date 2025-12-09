package com.jasamedika_test.hrapp.service.auth;

import java.util.Optional;

import com.jasamedika_test.hrapp.dto.auth.InitDataResponseDTO;
import com.jasamedika_test.hrapp.entity.master.*;
import com.jasamedika_test.hrapp.repository.*;
import org.hibernate.usertype.UserType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.jasamedika_test.hrapp.dto.auth.InitDataRequestDTO;
import com.jasamedika_test.hrapp.dto.common.ApiResponse;
import com.jasamedika_test.hrapp.entity.UserAccount;
import com.jasamedika_test.hrapp.entity.enums.ProfileType;
import com.jasamedika_test.hrapp.exception.ConflictException;
import com.jasamedika_test.hrapp.util.DateUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
    private final String DEFAULT_PASSWORD = "Welcome@123";
    private final UserAccountRepository userAccountRepository;
    private final MasterJabatanRepository masterJabatanRepository;
    private final MasterDepartemenRepository masterDepartemenRepository;
    private final MasterUnitKerjaRepository masterUnitKerjaRepository;
    private final MasterJenisKelaminRepository masterJenisKelaminRepository;
    private final MasterPendidikanRepository masterPendidikanRepository;

    public ResponseEntity<ApiResponse<Object>> initData(InitDataRequestDTO request) {
        try {
            String email = generatedEmail(request.getNamaAdmin(), request.getPerusahaan());
            String password = generatedPassword();
            log.info("Email: {}", email);
            log.info("Password: {}", password);

            validateExistEmail(email);

            UserAccount userAccount = UserAccount.builder()
                    .profile(ProfileType.ADMIN)
                    .email(email)
                    .namaLengkap(request.getNamaAdmin())
                    .tempatLahir("Bandung")
                    .tanggalLahir(DateUtils.toEpoch("1996-10-24"))
                    .nikUser("1234567890")
                    .jabatan(getMasterJabatan())
                    .departemen(getMasterDepartemen())
                    .unitKerja(getMasterUnitKerja())
                    .jenisKelamin(getMasterJenisKelamin())
                    .pendidikan(getMasterPendidikan())
                    .password(password)
                    .photo("default.png")
                    .build();

            userAccountRepository.save(userAccount);

            InitDataResponseDTO response = new InitDataResponseDTO();
            response.setEmail(userAccount.getEmail());
            response.setPassword(DEFAULT_PASSWORD);
            response.setProfile(userAccount.getProfile().name());

            return ResponseEntity.ok(ApiResponse.success("Data initialized successfully", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    private String generatedEmail(String namaAdmin, String perusahaan) {
        perusahaan = perusahaan.replace(" ", "_").toLowerCase();
        namaAdmin = namaAdmin.replace(" ", ".").toLowerCase();
        return namaAdmin + "@" + perusahaan + ".com";
    }

    private String generatedPassword() {
        return new BCryptPasswordEncoder().encode(DEFAULT_PASSWORD);
    }

    private MasterJabatan getMasterJabatan() {
        return masterJabatanRepository.findByNamaJabatan("Admin")
                .orElseThrow(() -> new ConflictException("Master Jabatan not found"));
    }

    private MasterDepartemen getMasterDepartemen() {
        return masterDepartemenRepository.findByNamaDepartemen("HRD").orElseThrow(() -> new ConflictException("Master Departemen not found"));
    }

    private MasterUnitKerja getMasterUnitKerja() {
        return masterUnitKerjaRepository.findByNamaUnitKerja("Head Office")
                .orElseThrow(() -> new ConflictException("Master Unit Kerja not found"));
    }

    private MasterJenisKelamin getMasterJenisKelamin() {
        return masterJenisKelaminRepository.findByNamaJenisKelamin("Laki-laki")
                .orElseThrow(() -> new ConflictException("Master Jenis Kelamin not found"));
    }

    private MasterPendidikan getMasterPendidikan() {
        return masterPendidikanRepository.findByNamaPendidikan("S1")
                .orElseThrow(() -> new ConflictException("Master Pendidikan not found"));
    }

    private void validateExistEmail(String email) {
        Optional<UserAccount> existAccount = userAccountRepository.findByEmail(email);

        if (existAccount.isPresent()) {
            throw new ConflictException("Email already exists");
        }
    }
}
