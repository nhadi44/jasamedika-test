package com.jasamedika_test.hrapp.repository;

import com.jasamedika_test.hrapp.entity.master.MasterJenisKelamin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MasterJenisKelaminRepository extends JpaRepository<MasterJenisKelamin, UUID> {
    Optional<MasterJenisKelamin> findByNamaJenisKelamin(String namaJenisKelamin);
}
