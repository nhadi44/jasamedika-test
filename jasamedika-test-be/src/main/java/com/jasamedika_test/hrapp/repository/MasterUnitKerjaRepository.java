package com.jasamedika_test.hrapp.repository;

import com.jasamedika_test.hrapp.entity.master.MasterUnitKerja;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MasterUnitKerjaRepository extends JpaRepository<MasterUnitKerja, UUID> {
    Optional<MasterUnitKerja> findByNamaUnitKerja(String namaUnitKerja);
}
