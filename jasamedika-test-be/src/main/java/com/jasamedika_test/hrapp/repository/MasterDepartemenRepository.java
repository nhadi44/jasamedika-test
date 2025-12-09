package com.jasamedika_test.hrapp.repository;

import com.jasamedika_test.hrapp.entity.master.MasterDepartemen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MasterDepartemenRepository extends JpaRepository<MasterDepartemen, UUID> {
    Optional<MasterDepartemen> findByNamaDepartemen(String namaDepartemen);
}
