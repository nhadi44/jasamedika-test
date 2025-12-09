package com.jasamedika_test.hrapp.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jasamedika_test.hrapp.entity.master.MasterJabatan;

public interface MasterJabatanRepository extends JpaRepository<MasterJabatan, UUID> {
    Optional<MasterJabatan> findByNamaJabatan(String namaJabatan);
}
